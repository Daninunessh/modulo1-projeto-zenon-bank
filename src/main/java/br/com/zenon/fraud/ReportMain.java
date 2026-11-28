package br.com.zenon.fraud;

import br.com.zenon.fraud.TransactionReport.Statistics;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import java.util.ResourceBundle;

public class ReportMain {

    void main(String[] args) {

        String language = args.length > 0 ? args[0] : "pt";
        var locale = Locale.of(language);
        NumberFormat integerFormatter = NumberFormat.getIntegerInstance(locale);
        NumberFormat currencyFormatter = DecimalFormat.getCurrencyInstance(locale);
        currencyFormatter.setCurrency(Currency.getInstance("USD"));

        ResourceBundle resourceBundle = ResourceBundle.getBundle("report", locale);

        TransactionReport transactionReport = new TransactionReport();
        Statistics statistics = transactionReport.generateReport("data/paysim.csv");

        integerFormatter.format(statistics.totalTransactions());

        String fmtTotalTransactions = integerFormatter.format(statistics.totalTransactions());
        String fmtTotalFrauds = integerFormatter.format(statistics.totalFrauds());
        String fmtTotalAmounts = currencyFormatter.format(statistics.totalAmounts());

        String msgTotalTransactions = resourceBundle.getString("label.total.transactions");
        String msgTotalFrauds = resourceBundle.getString("label.total.frauds");
        String msgTotalAmounts = resourceBundle.getString("label.total.amounts");

        IO.println("""
                %s: %s
                %s: %s
                %s: %s
                """.formatted(
                        msgTotalTransactions, fmtTotalTransactions,
                        msgTotalFrauds, fmtTotalFrauds,
                        msgTotalAmounts, fmtTotalAmounts));
    }

}

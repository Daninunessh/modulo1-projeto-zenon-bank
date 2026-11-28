package br.com.zenon.fraud;

import br.com.zenon.fraud.TransactionReport.Statistics;
public class ReportMain {

    void main() {

        TransactionReport transactionReport = new TransactionReport();
        Statistics statistics = transactionReport.generateReport("data/paysim.csv");

        IO.println("""
                Total de linhas: %d
                Total de fraudes: %d
                Valor total transacionado: %.2f
                """.formatted(statistics.totalTransactions(), statistics.totalFrauds(), statistics.totalAmounts()));
    }

}

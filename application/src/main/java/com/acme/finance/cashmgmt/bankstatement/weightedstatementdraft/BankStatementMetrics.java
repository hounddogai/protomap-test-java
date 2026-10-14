package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;

public final class BankStatementMetrics {
    private BankStatementMetrics() {}

    /** Starts a bank statement metric in status requested. */
    public static BankStatementMetric newBankStatementMetric(String code, String name) {
        return new BankStatementMetric(
                code,
                name,
                0.0,
                new ArrayList<>(),
                0,
                0.0,
                0.0,
                0,
                0,
                false,
                BankStatementMetricStatus.REQUESTED);
    }
}

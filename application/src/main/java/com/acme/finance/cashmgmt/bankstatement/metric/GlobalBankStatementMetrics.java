package com.acme.finance.cashmgmt.bankstatement.metric;

public final class GlobalBankStatementMetrics {
    private GlobalBankStatementMetrics() {}

    /** Starts a global bank statement metric in status planned. */
    public static GlobalBankStatementMetric newGlobalBankStatementMetric(String code, String title) {
        return new GlobalBankStatementMetric(code, title, 0.0, "", 0, "", GlobalBankStatementMetricStatus.PLANNED);
    }
}

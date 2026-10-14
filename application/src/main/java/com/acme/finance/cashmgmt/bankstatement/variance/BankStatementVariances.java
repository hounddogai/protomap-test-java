package com.acme.finance.cashmgmt.bankstatement.variance;

public final class BankStatementVariances {
    private BankStatementVariances() {}

    /** Starts a bank statement variance in status idle. */
    public static BankStatementVariance newBankStatementVariance(String code, String label) {
        return new BankStatementVariance(
                code,
                label,
                0.0,
                "",
                0,
                "",
                0.0,
                0,
                "",
                0.0,
                BankStatementVarianceStatus.IDLE);
    }
}

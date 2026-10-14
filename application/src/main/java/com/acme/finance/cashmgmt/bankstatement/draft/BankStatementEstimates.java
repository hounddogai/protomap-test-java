package com.acme.finance.cashmgmt.bankstatement.draft;

public final class BankStatementEstimates {
    private BankStatementEstimates() {}

    /** Starts a bank statement estimate in status new. */
    public static BankStatementEstimate newBankStatementEstimate(String code, String label) {
        return new BankStatementEstimate(code, label, 0.0, 0.0, 0.0, BankStatementEstimateStatus.NEW);
    }
}

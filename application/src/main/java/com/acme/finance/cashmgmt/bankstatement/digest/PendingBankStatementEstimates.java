package com.acme.finance.cashmgmt.bankstatement.digest;

public final class PendingBankStatementEstimates {
    private PendingBankStatementEstimates() {}

    /** Starts a pending bank statement estimate in status requested. */
    public static PendingBankStatementEstimate newPendingBankStatementEstimate(String code, String name) {
        return new PendingBankStatementEstimate(code, name, 0, "", "", 0, PendingBankStatementEstimateStatus.REQUESTED);
    }
}

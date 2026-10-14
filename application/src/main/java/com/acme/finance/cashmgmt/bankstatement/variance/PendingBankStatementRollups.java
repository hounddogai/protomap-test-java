package com.acme.finance.cashmgmt.bankstatement.variance;

public final class PendingBankStatementRollups {
    private PendingBankStatementRollups() {}

    /** Starts a pending bank statement rollup in status idle. */
    public static PendingBankStatementRollup newPendingBankStatementRollup(String code, String label) {
        return new PendingBankStatementRollup(code, label, 0, 0.0, "", PendingBankStatementRollupStatus.IDLE);
    }
}

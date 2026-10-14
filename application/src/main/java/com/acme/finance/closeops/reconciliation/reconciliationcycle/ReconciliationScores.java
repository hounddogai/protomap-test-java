package com.acme.finance.closeops.reconciliation.reconciliationcycle;

public final class ReconciliationScores {
    private ReconciliationScores() {}

    /** Starts a reconciliation score in status new. */
    public static ReconciliationScore newReconciliationScore(String code, String name) {
        return new ReconciliationScore(code, name, "", 0, false, ReconciliationScoreStatus.NEW);
    }
}

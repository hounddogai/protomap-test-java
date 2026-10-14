package com.acme.finance.closeops.elimination.variance;

public final class PendingEliminationExceptions {
    private PendingEliminationExceptions() {}

    /** Starts a pending elimination exception in status open. */
    public static PendingEliminationException newPendingEliminationException(String code, String title) {
        return new PendingEliminationException(code, title, 0, "", false, 0, 0, PendingEliminationExceptionStatus.OPEN);
    }
}

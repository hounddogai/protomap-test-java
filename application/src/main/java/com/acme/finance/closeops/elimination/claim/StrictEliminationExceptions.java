package com.acme.finance.closeops.elimination.claim;

public final class StrictEliminationExceptions {
    private StrictEliminationExceptions() {}

    /** Starts a strict elimination exception in status created. */
    public static StrictEliminationException newStrictEliminationException(String code, String name) {
        return new StrictEliminationException(code, name, false, "", "", 0.0, StrictEliminationExceptionStatus.CREATED);
    }
}

package com.acme.finance.credit.covenant.covenantclaim;

public final class CovenantExceptions {
    private CovenantExceptions() {}

    /** Starts a covenant exception in status requested. */
    public static CovenantException newCovenantException(String code, String title) {
        return new CovenantException(code, title, 0.0, 0, "", 0.0, 0.0, CovenantExceptionStatus.REQUESTED);
    }
}

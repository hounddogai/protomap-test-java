package com.acme.finance.regreport.filing.estimate;

public final class PrimaryFilingExceptions {
    private PrimaryFilingExceptions() {}

    /** Starts a primary filing exception in status requested. */
    public static PrimaryFilingException newPrimaryFilingException(String code, String label) {
        return new PrimaryFilingException(
                code,
                label,
                0.0,
                "",
                0.0,
                "",
                0.0,
                0,
                "",
                0.0,
                0,
                PrimaryFilingExceptionStatus.REQUESTED);
    }
}

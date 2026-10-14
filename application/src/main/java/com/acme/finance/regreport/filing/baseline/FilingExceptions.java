package com.acme.finance.regreport.filing.baseline;

public final class FilingExceptions {
    private FilingExceptions() {}

    /** Starts a filing exception in status proposed. */
    public static FilingException newFilingException(String code, String label) {
        return new FilingException(code, label, "", 0.0, 0, 0.0, "", FilingExceptionStatus.PROPOSED);
    }
}

package com.acme.finance.leasing.rightofuse.exception;

public final class RightOfUseExceptions {
    private RightOfUseExceptions() {}

    /** Starts a right of use exception in status created. */
    public static RightOfUseException newRightOfUseException(String code, String name) {
        return new RightOfUseException(code, name, 0.0, 0, 0.0, 0.0, 0, RightOfUseExceptionStatus.CREATED);
    }
}

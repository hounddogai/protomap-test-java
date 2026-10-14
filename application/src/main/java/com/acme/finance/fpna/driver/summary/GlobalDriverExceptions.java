package com.acme.finance.fpna.driver.summary;

public final class GlobalDriverExceptions {
    private GlobalDriverExceptions() {}

    /** Starts a global driver exception in status created. */
    public static GlobalDriverException newGlobalDriverException(String code, String title) {
        return new GlobalDriverException(
                code,
                title,
                0.0,
                "",
                "",
                0.0,
                "",
                "",
                0.0,
                GlobalDriverExceptionStatus.CREATED);
    }
}

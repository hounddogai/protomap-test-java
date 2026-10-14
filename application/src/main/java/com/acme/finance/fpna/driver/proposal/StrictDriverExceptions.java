package com.acme.finance.fpna.driver.proposal;

public final class StrictDriverExceptions {
    private StrictDriverExceptions() {}

    /** Starts a strict driver exception in status draft. */
    public static StrictDriverException newStrictDriverException(String code, String name) {
        return new StrictDriverException(code, name, 0, "", 0.0, 0.0, StrictDriverExceptionStatus.DRAFT);
    }
}

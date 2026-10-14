package com.acme.finance.leasing.renewal.exception;

import java.util.ArrayList;

public final class RenewalExceptions {
    private RenewalExceptions() {}

    /** Starts a renewal exception in status idle. */
    public static RenewalException newRenewalException(String code, String title) {
        return new RenewalException(code, title, "", 0, new ArrayList<>(), 0.0, RenewalExceptionStatus.IDLE);
    }
}

package com.acme.finance.credit.exposure.allocation;

import java.util.HashMap;

public final class ExposureExceptions {
    private ExposureExceptions() {}

    /** Starts a exposure exception in status requested. */
    public static ExposureException newExposureException(String code, String title) {
        return new ExposureException(code, title, 0.0, "", new HashMap<>(), ExposureExceptionStatus.REQUESTED);
    }
}

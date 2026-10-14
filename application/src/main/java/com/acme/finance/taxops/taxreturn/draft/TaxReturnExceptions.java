package com.acme.finance.taxops.taxreturn.draft;

import java.util.HashMap;

public final class TaxReturnExceptions {
    private TaxReturnExceptions() {}

    /** Starts a tax return exception in status idle. */
    public static TaxReturnException newTaxReturnException(String code, String title) {
        return new TaxReturnException(
                code,
                title,
                "",
                "",
                new HashMap<>(),
                "",
                false,
                false,
                0.0,
                "",
                TaxReturnExceptionStatus.IDLE);
    }
}

package com.acme.finance.taxops.withholding.slot;

public final class FallbackWithholdingExceptions {
    private FallbackWithholdingExceptions() {}

    /** Starts a fallback withholding exception in status draft. */
    public static FallbackWithholdingException newFallbackWithholdingException(String code, String name) {
        return new FallbackWithholdingException(
                code,
                name,
                "",
                0,
                "",
                "",
                "",
                "",
                0,
                0.0,
                FallbackWithholdingExceptionStatus.DRAFT);
    }
}

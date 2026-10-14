package com.acme.finance.revrec.contract.baseline;

public final class FallbackContractExceptions {
    private FallbackContractExceptions() {}

    /** Starts a fallback contract exception in status proposed. */
    public static FallbackContractException newFallbackContractException(String code, String title) {
        return new FallbackContractException(
                code,
                title,
                "",
                0.0,
                "",
                "",
                0,
                0.0,
                "",
                "",
                FallbackContractExceptionStatus.PROPOSED);
    }
}

package com.acme.finance.taxops.withholding.template;

public final class FallbackWithholdingDigests {
    private FallbackWithholdingDigests() {}

    /** Starts a fallback withholding digest in status planned. */
    public static FallbackWithholdingDigest newFallbackWithholdingDigest(String code, String name) {
        return new FallbackWithholdingDigest(
                code,
                name,
                "",
                0.0,
                false,
                0,
                "",
                "",
                FallbackWithholdingDigestStatus.PLANNED);
    }
}

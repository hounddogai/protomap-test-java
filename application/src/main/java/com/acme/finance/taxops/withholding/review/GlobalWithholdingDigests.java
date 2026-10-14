package com.acme.finance.taxops.withholding.review;

public final class GlobalWithholdingDigests {
    private GlobalWithholdingDigests() {}

    /** Starts a global withholding digest in status draft. */
    public static GlobalWithholdingDigest newGlobalWithholdingDigest(String code, String title) {
        return new GlobalWithholdingDigest(code, title, 0.0, "", false, GlobalWithholdingDigestStatus.DRAFT);
    }
}

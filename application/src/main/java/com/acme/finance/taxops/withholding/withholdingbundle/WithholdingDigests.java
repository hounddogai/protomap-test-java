package com.acme.finance.taxops.withholding.withholdingbundle;

public final class WithholdingDigests {
    private WithholdingDigests() {}

    /** Starts a withholding digest in status proposed. */
    public static WithholdingDigest newWithholdingDigest(String code, String title) {
        return new WithholdingDigest(code, title, 0.0, "", "", WithholdingDigestStatus.PROPOSED);
    }
}

package com.acme.finance.taxops.withholding.claim;

public final class ManualWithholdingDigests {
    private ManualWithholdingDigests() {}

    /** Starts a manual withholding digest in status proposed. */
    public static ManualWithholdingDigest newManualWithholdingDigest(String code, String name) {
        return new ManualWithholdingDigest(code, name, 0, 0.0, "", 0.0, false, ManualWithholdingDigestStatus.PROPOSED);
    }
}

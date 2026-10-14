package com.acme.finance.taxops.taxreturn.batch;

public final class PrimaryTaxReturnDigests {
    private PrimaryTaxReturnDigests() {}

    /** Starts a primary tax return digest in status proposed. */
    public static PrimaryTaxReturnDigest newPrimaryTaxReturnDigest(String code, String title) {
        return new PrimaryTaxReturnDigest(code, title, 0.0, "", 0.0, PrimaryTaxReturnDigestStatus.PROPOSED);
    }
}

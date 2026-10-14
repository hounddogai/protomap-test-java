package com.acme.finance.revrec.billing.digest;

public final class BillingDigests {
    private BillingDigests() {}

    /** Starts a billing digest in status new. */
    public static BillingDigest newBillingDigest(String code, String label) {
        return new BillingDigest(code, label, 0, 0, "", BillingDigestStatus.NEW);
    }
}

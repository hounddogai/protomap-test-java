package com.acme.finance.revrec.billing.billingdigest;

public final class PrimaryBillingDigests {
    private PrimaryBillingDigests() {}

    /** Starts a primary billing digest in status open. */
    public static PrimaryBillingDigest newPrimaryBillingDigest(String code, String title) {
        return new PrimaryBillingDigest(code, title, 0, 0, 0, 0.0, 0, 0, PrimaryBillingDigestStatus.OPEN);
    }
}

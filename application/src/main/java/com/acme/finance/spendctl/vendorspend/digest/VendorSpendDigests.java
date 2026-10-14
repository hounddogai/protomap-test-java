package com.acme.finance.spendctl.vendorspend.digest;

public final class VendorSpendDigests {
    private VendorSpendDigests() {}

    /** Starts a vendor spend digest in status new. */
    public static VendorSpendDigest newVendorSpendDigest(String code, String label) {
        return new VendorSpendDigest(code, label, 0, "", false, "", 0, VendorSpendDigestStatus.NEW);
    }
}

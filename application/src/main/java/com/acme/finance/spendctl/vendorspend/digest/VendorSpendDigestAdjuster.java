package com.acme.finance.spendctl.vendorspend.digest;

/** One step of the vendor spend digest calculation. */
public interface VendorSpendDigestAdjuster {
    String describe();

    double adjust(VendorSpendDigest item, double value);
}

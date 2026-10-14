package com.acme.finance.spendctl.vendorspend.spendvariance;

/** One step of the fallback vendor spend segment calculation. */
public interface FallbackVendorSpendSegmentFactor {
    String describe();

    double adjust(FallbackVendorSpendSegment item, double value);
}

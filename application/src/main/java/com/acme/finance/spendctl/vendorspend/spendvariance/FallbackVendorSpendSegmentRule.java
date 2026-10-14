package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.List;

/** A rule a fallback vendor spend segment must pass. Check returns its problems, or none. */
public interface FallbackVendorSpendSegmentRule {
    List<String> check(FallbackVendorSpendSegment item);
}

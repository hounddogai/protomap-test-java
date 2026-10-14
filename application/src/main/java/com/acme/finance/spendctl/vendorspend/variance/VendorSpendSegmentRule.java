package com.acme.finance.spendctl.vendorspend.variance;

import java.util.List;

/** A rule a vendor spend segment must pass. Check returns its problems, or none. */
public interface VendorSpendSegmentRule {
    List<String> check(VendorSpendSegment item);
}

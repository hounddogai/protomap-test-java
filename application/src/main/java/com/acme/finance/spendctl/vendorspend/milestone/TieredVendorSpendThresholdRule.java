package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.List;

/** A rule a tiered vendor spend threshold must pass. Check returns its problems, or none. */
public interface TieredVendorSpendThresholdRule {
    List<String> check(TieredVendorSpendThreshold item);
}

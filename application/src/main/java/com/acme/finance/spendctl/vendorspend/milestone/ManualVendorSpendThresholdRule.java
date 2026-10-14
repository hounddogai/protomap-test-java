package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.List;

/** A rule a manual vendor spend threshold must pass. Check returns its problems, or none. */
public interface ManualVendorSpendThresholdRule {
    List<String> check(ManualVendorSpendThreshold item);
}

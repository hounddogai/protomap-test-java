package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.List;

/** A rule a global vendor spend threshold must pass. Check returns its problems, or none. */
public interface GlobalVendorSpendThresholdRule {
    List<String> check(GlobalVendorSpendThreshold item);
}

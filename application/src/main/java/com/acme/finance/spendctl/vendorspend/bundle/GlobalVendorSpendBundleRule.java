package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.List;

/** A rule a global vendor spend bundle must pass. Check returns its problems, or none. */
public interface GlobalVendorSpendBundleRule {
    List<String> check(GlobalVendorSpendBundle item);
}

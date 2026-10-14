package com.acme.finance.spendctl.vendorspend.digest;

import java.util.List;

/** A rule a vendor spend bundle must pass. Check returns its problems, or none. */
public interface VendorSpendBundleRule {
    List<String> check(VendorSpendBundle item);
}

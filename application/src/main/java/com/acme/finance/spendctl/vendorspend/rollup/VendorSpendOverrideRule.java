package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.List;

/** A rule a vendor spend override must pass. Check returns its problems, or none. */
public interface VendorSpendOverrideRule {
    List<String> check(VendorSpendOverride item);
}

package com.acme.finance.spendctl.vendorspend.window;

import java.util.List;

/** A rule a vendor spend tier must pass. Check returns its problems, or none. */
public interface VendorSpendTierRule {
    List<String> check(VendorSpendTier item);
}

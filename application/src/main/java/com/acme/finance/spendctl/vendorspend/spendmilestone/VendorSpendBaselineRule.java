package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.List;

/** A rule a vendor spend baseline must pass. Check returns its problems, or none. */
public interface VendorSpendBaselineRule {
    List<String> check(VendorSpendBaseline item);
}

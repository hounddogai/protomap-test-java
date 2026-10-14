package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.List;

/** A rule a default vendor spend group must pass. Check returns its problems, or none. */
public interface DefaultVendorSpendGroupRule {
    List<String> check(DefaultVendorSpendGroup item);
}

package com.acme.finance.spendctl.vendorspend.budget;

import java.util.List;

/** A rule a vendor spend group must pass. Check returns its problems, or none. */
public interface VendorSpendGroupRule {
    List<String> check(VendorSpendGroup item);
}

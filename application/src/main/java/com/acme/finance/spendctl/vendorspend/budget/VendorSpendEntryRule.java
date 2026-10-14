package com.acme.finance.spendctl.vendorspend.budget;

import java.util.List;

/** A rule a vendor spend entry must pass. Check returns its problems, or none. */
public interface VendorSpendEntryRule {
    List<String> check(VendorSpendEntry item);
}

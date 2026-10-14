package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.List;

/** A rule a vendor spend profile must pass. Check returns its problems, or none. */
public interface VendorSpendProfileRule {
    List<String> check(VendorSpendProfile item);
}

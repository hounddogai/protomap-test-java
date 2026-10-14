package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.List;

/** A rule a vendor spend rollup must pass. Check returns its problems, or none. */
public interface VendorSpendRollupRule {
    List<String> check(VendorSpendRollup item);
}

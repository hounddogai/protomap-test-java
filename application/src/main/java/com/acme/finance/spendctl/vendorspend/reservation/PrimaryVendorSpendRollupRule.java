package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.List;

/** A rule a primary vendor spend rollup must pass. Check returns its problems, or none. */
public interface PrimaryVendorSpendRollupRule {
    List<String> check(PrimaryVendorSpendRollup item);
}

package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.List;

/** A rule a rolling vendor spend baseline must pass. Check returns its problems, or none. */
public interface RollingVendorSpendBaselineRule {
    List<String> check(RollingVendorSpendBaseline item);
}

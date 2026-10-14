package com.acme.finance.spendctl.vendorspend.plan;

import java.util.List;

/** A rule a lenient vendor spend baseline must pass. Check returns its problems, or none. */
public interface LenientVendorSpendBaselineRule {
    List<String> check(LenientVendorSpendBaseline item);
}

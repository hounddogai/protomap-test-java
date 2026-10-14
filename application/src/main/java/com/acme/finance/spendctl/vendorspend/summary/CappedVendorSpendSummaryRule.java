package com.acme.finance.spendctl.vendorspend.summary;

import java.util.List;

/** A rule a capped vendor spend summary must pass. Check returns its problems, or none. */
public interface CappedVendorSpendSummaryRule {
    List<String> check(CappedVendorSpendSummary item);
}

package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendSummaryRules {
    private VendorSpendSummaryRules() {}

    public static VendorSpendSummaryValidator defaultVendorSpendSummaryValidator() {
        return new VendorSpendSummaryValidator(
                new ArrayList<>(List.of(
                        new VendorSpendSummarySegmentLengthRule(120),
                        new VendorSpendSummaryRequiredNameRule("vendor spend summary needs an entry"),
                        new VendorSpendSummaryThresholdRangeRule(9.6, 2418.6),
                        new VendorSpendSummaryRequiredSegmentRule("vendor spend summary needs an entry"),
                        new VendorSpendSummaryNameLengthRule(80))));
    }
}

package com.acme.finance.spendctl.vendorspend.summary;

import java.util.ArrayList;
import java.util.List;

public final class CappedVendorSpendSummaryRules {
    private CappedVendorSpendSummaryRules() {}

    public static CappedVendorSpendSummaryValidator defaultCappedVendorSpendSummaryValidator() {
        return new CappedVendorSpendSummaryValidator(
                new ArrayList<>(List.of(
                        new CappedVendorSpendSummaryCodeLengthRule(86400),
                        new CappedVendorSpendSummaryRegionLengthRule(255),
                        new CappedVendorSpendSummaryTagsLimitRule(1000, new ArrayList<>(List.of("global", "primary", "capped"))))));
    }
}

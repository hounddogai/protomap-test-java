package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDeferralSummaryRules {
    private GlobalDeferralSummaryRules() {}

    public static GlobalDeferralSummaryValidator defaultGlobalDeferralSummaryValidator() {
        return new GlobalDeferralSummaryValidator(
                new ArrayList<>(List.of(
                        new GlobalDeferralSummaryVersionRangeRule(64, 64),
                        new GlobalDeferralSummaryRequiredCategoryRule("global deferral summary needs a value"),
                        new GlobalDeferralSummaryRetriesRangeRule(16, 80),
                        new GlobalDeferralSummaryInvoiceRefLengthRule(255))));
    }
}

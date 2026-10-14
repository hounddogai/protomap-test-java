package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryDeferralSummaryRules {
    private PrimaryDeferralSummaryRules() {}

    public static PrimaryDeferralSummaryValidator defaultPrimaryDeferralSummaryValidator() {
        return new PrimaryDeferralSummaryValidator(
                new ArrayList<>(List.of(
                        new PrimaryDeferralSummaryCodeLengthRule(32),
                        new PrimaryDeferralSummaryRequiredCodeRule("primary deferral summary needs this field"),
                        new PrimaryDeferralSummaryAllowedLabelRule(new ArrayList<>()),
                        new PrimaryDeferralSummaryCeilingRangeRule(7.6, 165.6))));
    }
}

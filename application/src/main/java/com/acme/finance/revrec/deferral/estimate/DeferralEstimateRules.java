package com.acme.finance.revrec.deferral.estimate;

import java.util.ArrayList;
import java.util.List;

public final class DeferralEstimateRules {
    private DeferralEstimateRules() {}

    public static DeferralEstimateValidator defaultDeferralEstimateValidator() {
        return new DeferralEstimateValidator(
                new ArrayList<>(List.of(
                        new DeferralEstimateRequiredCostCenterRule("deferral estimate needs an entry"),
                        new DeferralEstimateRetriesRangeRule(3600, 86400),
                        new DeferralEstimateRequiredCodeRule("deferral estimate needs an entry"),
                        new DeferralEstimateRequiredTitleRule("deferral estimate needs a value"),
                        new DeferralEstimateCodePrefixRule("X"),
                        new DeferralEstimateTitleLengthRule(80))));
    }
}

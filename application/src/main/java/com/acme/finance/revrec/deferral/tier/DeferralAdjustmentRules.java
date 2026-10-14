package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public final class DeferralAdjustmentRules {
    private DeferralAdjustmentRules() {}

    public static DeferralAdjustmentValidator defaultDeferralAdjustmentValidator() {
        return new DeferralAdjustmentValidator(
                new ArrayList<>(List.of(
                        new DeferralAdjustmentInterestRateRangeRule(4.9, 2824.5),
                        new DeferralAdjustmentCostRangeRule(6.6, 4445.4),
                        new DeferralAdjustmentBatchSizeRangeRule(64, 86400),
                        new DeferralAdjustmentRequiredTitleRule("deferral adjustment needs an entry"),
                        new DeferralAdjustmentTitleLengthRule(86400),
                        new DeferralAdjustmentAllowedTitleRule(new ArrayList<>()))));
    }
}

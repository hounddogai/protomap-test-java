package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public final class DeferralTierRules {
    private DeferralTierRules() {}

    public static DeferralTierValidator defaultDeferralTierValidator() {
        return new DeferralTierValidator(
                new ArrayList<>(List.of(
                        new DeferralTierSequenceRangeRule(64, 1000),
                        new DeferralTierAmountRangeRule(7.7, 2209.5),
                        new DeferralTierTitleLengthRule(1000),
                        new DeferralTierRequiredCodeRule("deferral tier needs a value"),
                        new DeferralTierRequiredGlAccountRule("deferral tier needs this field"),
                        new DeferralTierCodePrefixRule("ACM"))));
    }
}

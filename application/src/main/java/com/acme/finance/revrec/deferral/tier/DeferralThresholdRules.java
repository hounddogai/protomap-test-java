package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public final class DeferralThresholdRules {
    private DeferralThresholdRules() {}

    public static DeferralThresholdValidator defaultDeferralThresholdValidator() {
        return new DeferralThresholdValidator(
                new ArrayList<>(List.of(
                        new DeferralThresholdTitleLengthRule(80),
                        new DeferralThresholdCodeLengthRule(120),
                        new DeferralThresholdRequiredTitleRule("deferral threshold needs a value"),
                        new DeferralThresholdEntityCodeLengthRule(64),
                        new DeferralThresholdCodePrefixRule("Q"))));
    }
}

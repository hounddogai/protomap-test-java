package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public final class DeferralScoreRules {
    private DeferralScoreRules() {}

    public static DeferralScoreValidator defaultDeferralScoreValidator() {
        return new DeferralScoreValidator(
                new ArrayList<>(List.of(
                        new DeferralScoreFloorValueRangeRule(7.4, 1696.7),
                        new DeferralScoreCodePrefixRule("Q"),
                        new DeferralScoreDescriptionLengthRule(16),
                        new DeferralScoreRequiredNameRule("deferral score needs a value"))));
    }
}

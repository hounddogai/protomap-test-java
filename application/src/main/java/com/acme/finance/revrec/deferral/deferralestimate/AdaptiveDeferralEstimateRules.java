package com.acme.finance.revrec.deferral.deferralestimate;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDeferralEstimateRules {
    private AdaptiveDeferralEstimateRules() {}

    public static AdaptiveDeferralEstimateValidator defaultAdaptiveDeferralEstimateValidator() {
        return new AdaptiveDeferralEstimateValidator(
                new ArrayList<>(List.of(
                        new AdaptiveDeferralEstimateEndsAtRangeRule(120, 1000),
                        new AdaptiveDeferralEstimateRequiredCounterpartyRule("adaptive deferral estimate needs a value"),
                        new AdaptiveDeferralEstimateAllowedReviewerRule(new ArrayList<>(List.of("strict"))))));
    }
}

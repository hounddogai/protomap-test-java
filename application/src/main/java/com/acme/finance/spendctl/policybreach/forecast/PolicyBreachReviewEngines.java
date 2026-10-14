package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachReviewEngines {
    private PolicyBreachReviewEngines() {}

    public static PolicyBreachReviewEngine defaultPolicyBreachReviewEngine(Registry flags) {
        return new PolicyBreachReviewEngine(
                new ArrayList<>(List.of(
                        new MinimumPolicyBreachReviewAdjuster(44.9),
                        new CategoryPolicyBreachReviewAdjuster(
                                new HashMap<>(Map.of("retail", 0.74, "west", 1.07, "south", 0.78))),
                        new CapPolicyBreachReviewAdjuster(37702.0),
                        new PercentPolicyBreachReviewAdjuster(-13.8),
                        new FlaggedPolicyBreachReviewAdjuster(flags, "policy-breach-review-weighted", 6.5),
                        new PolicyBreachReviewRetriesOffsetAdjuster(1.23))),
                new ArrayList<>(),
                2.3,
                64622.0);
    }
}

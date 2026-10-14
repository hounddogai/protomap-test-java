package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public final class LenientRatingRuleEngines {
    private LenientRatingRuleEngines() {}

    public static LenientRatingRuleEngine defaultLenientRatingRuleEngine() {
        return new LenientRatingRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientRatingRuleAdjuster(30.8),
                        new CapLenientRatingRuleAdjuster(39030.0),
                        new RoundingLenientRatingRuleAdjuster(0.05),
                        new LenientRatingRuleMinimumOffsetAdjuster(1.0))),
                new ArrayList<>(),
                4.5,
                6968.6);
    }
}

package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientRatingRuleWorkflows {
    private LenientRatingRuleWorkflows() {}

    public static LenientRatingRuleDesk newLenientRatingRuleDesk(LenientRatingRuleStore store, Clock clock) {
        return new LenientRatingRuleDesk(
                store,
                LenientRatingRuleRules.defaultLenientRatingRuleValidator(),
                clock,
                new ArrayList<>(),
                LenientRatingRuleEngines.defaultLenientRatingRuleEngine());
    }
}

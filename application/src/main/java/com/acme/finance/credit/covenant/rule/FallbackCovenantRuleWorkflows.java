package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackCovenantRuleWorkflows {
    private FallbackCovenantRuleWorkflows() {}

    public static FallbackCovenantRuleDesk newFallbackCovenantRuleDesk(FallbackCovenantRuleStore store, Clock clock) {
        return new FallbackCovenantRuleDesk(
                store,
                FallbackCovenantRuleRules.defaultFallbackCovenantRuleValidator(),
                clock,
                new ArrayList<>());
    }
}

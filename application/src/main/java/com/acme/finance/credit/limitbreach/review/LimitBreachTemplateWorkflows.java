package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachTemplateWorkflows {
    private LimitBreachTemplateWorkflows() {}

    public static LimitBreachTemplateManager newLimitBreachTemplateManager(LimitBreachTemplateStore store, Clock clock) {
        return new LimitBreachTemplateManager(
                store,
                LimitBreachTemplateRules.defaultLimitBreachTemplateValidator(),
                clock,
                new ArrayList<>());
    }
}

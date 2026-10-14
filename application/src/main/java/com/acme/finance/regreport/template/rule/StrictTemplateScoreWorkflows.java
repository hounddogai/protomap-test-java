package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictTemplateScoreWorkflows {
    private StrictTemplateScoreWorkflows() {}

    public static StrictTemplateScoreDesk newStrictTemplateScoreDesk(StrictTemplateScoreStore store, Clock clock) {
        return new StrictTemplateScoreDesk(
                store,
                StrictTemplateScoreRules.defaultStrictTemplateScoreValidator(),
                clock,
                new ArrayList<>(),
                StrictTemplateScoreEngines.defaultStrictTemplateScoreEngine());
    }
}

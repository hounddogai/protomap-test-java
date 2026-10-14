package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictCreditLineScoreWorkflows {
    private StrictCreditLineScoreWorkflows() {}

    public static StrictCreditLineScoreService newStrictCreditLineScoreService(StrictCreditLineScoreStore store, Clock clock, Registry flags) {
        return new StrictCreditLineScoreService(
                store,
                StrictCreditLineScoreRules.defaultStrictCreditLineScoreValidator(),
                clock,
                new ArrayList<>(),
                StrictCreditLineScoreEngines.defaultStrictCreditLineScoreEngine(flags));
    }
}

package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredDriverBaselineWorkflows {
    private TieredDriverBaselineWorkflows() {}

    public static TieredDriverBaselineWorkflow newTieredDriverBaselineWorkflow(TieredDriverBaselineStore store, Clock clock) {
        return new TieredDriverBaselineWorkflow(
                store,
                TieredDriverBaselineRules.defaultTieredDriverBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}

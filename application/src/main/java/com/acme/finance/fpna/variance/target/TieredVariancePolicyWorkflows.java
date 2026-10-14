package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredVariancePolicyWorkflows {
    private TieredVariancePolicyWorkflows() {}

    public static TieredVariancePolicyWorkflow newTieredVariancePolicyWorkflow(TieredVariancePolicyStore store, Clock clock) {
        return new TieredVariancePolicyWorkflow(
                store,
                TieredVariancePolicyRules.defaultTieredVariancePolicyValidator(),
                clock,
                new ArrayList<>());
    }
}

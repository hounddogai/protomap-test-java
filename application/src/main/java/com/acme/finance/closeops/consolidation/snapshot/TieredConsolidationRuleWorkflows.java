package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredConsolidationRuleWorkflows {
    private TieredConsolidationRuleWorkflows() {}

    public static TieredConsolidationRuleWorkflow newTieredConsolidationRuleWorkflow(TieredConsolidationRuleStore store, Clock clock, Registry flags) {
        return new TieredConsolidationRuleWorkflow(
                store,
                TieredConsolidationRuleRules.defaultTieredConsolidationRuleValidator(),
                clock,
                new ArrayList<>(),
                TieredConsolidationRuleEngines.defaultTieredConsolidationRuleEngine(flags));
    }
}

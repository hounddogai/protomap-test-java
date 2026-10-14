package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalConsolidationClaimWorkflows {
    private GlobalConsolidationClaimWorkflows() {}

    public static GlobalConsolidationClaimManager newGlobalConsolidationClaimManager(GlobalConsolidationClaimStore store, Clock clock) {
        return new GlobalConsolidationClaimManager(
                store,
                GlobalConsolidationClaimRules.defaultGlobalConsolidationClaimValidator(),
                clock,
                new ArrayList<>());
    }
}

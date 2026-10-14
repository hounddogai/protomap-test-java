package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ConsolidationClaimWorkflows {
    private ConsolidationClaimWorkflows() {}

    public static ConsolidationClaimService newConsolidationClaimService(ConsolidationClaimStore store, Clock clock) {
        return new ConsolidationClaimService(
                store,
                ConsolidationClaimRules.defaultConsolidationClaimValidator(),
                clock,
                new ArrayList<>(),
                ConsolidationClaimEngines.defaultConsolidationClaimEngine());
    }
}

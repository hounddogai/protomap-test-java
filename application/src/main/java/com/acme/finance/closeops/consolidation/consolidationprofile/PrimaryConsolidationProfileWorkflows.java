package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryConsolidationProfileWorkflows {
    private PrimaryConsolidationProfileWorkflows() {}

    public static PrimaryConsolidationProfileService newPrimaryConsolidationProfileService(PrimaryConsolidationProfileStore store, Clock clock) {
        return new PrimaryConsolidationProfileService(
                store,
                PrimaryConsolidationProfileRules.defaultPrimaryConsolidationProfileValidator(),
                clock,
                new ArrayList<>());
    }
}

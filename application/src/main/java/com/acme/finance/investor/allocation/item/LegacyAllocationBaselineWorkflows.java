package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyAllocationBaselineWorkflows {
    private LegacyAllocationBaselineWorkflows() {}

    public static LegacyAllocationBaselineService newLegacyAllocationBaselineService(LegacyAllocationBaselineStore store, Clock clock) {
        return new LegacyAllocationBaselineService(
                store,
                LegacyAllocationBaselineRules.defaultLegacyAllocationBaselineValidator(),
                clock,
                new ArrayList<>(),
                LegacyAllocationBaselineEngines.defaultLegacyAllocationBaselineEngine());
    }
}

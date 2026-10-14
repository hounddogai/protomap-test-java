package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedFilingEntryWorkflows {
    private WeightedFilingEntryWorkflows() {}

    public static WeightedFilingEntryCoordinator newWeightedFilingEntryCoordinator(WeightedFilingEntryStore store, Clock clock, Registry flags) {
        return new WeightedFilingEntryCoordinator(
                store,
                WeightedFilingEntryRules.defaultWeightedFilingEntryValidator(),
                clock,
                new ArrayList<>(),
                WeightedFilingEntryEngines.defaultWeightedFilingEntryEngine(flags));
    }
}

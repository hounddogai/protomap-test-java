package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FilingVarianceWorkflows {
    private FilingVarianceWorkflows() {}

    public static FilingVarianceCoordinator newFilingVarianceCoordinator(FilingVarianceStore store, Clock clock, Registry flags) {
        return new FilingVarianceCoordinator(
                store,
                FilingVarianceRules.defaultFilingVarianceValidator(),
                clock,
                new ArrayList<>(),
                FilingVarianceEngines.defaultFilingVarianceEngine(flags));
    }
}

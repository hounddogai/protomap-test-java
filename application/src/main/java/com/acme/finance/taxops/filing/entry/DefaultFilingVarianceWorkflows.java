package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultFilingVarianceWorkflows {
    private DefaultFilingVarianceWorkflows() {}

    public static DefaultFilingVarianceDesk newDefaultFilingVarianceDesk(DefaultFilingVarianceStore store, Clock clock, Registry flags) {
        return new DefaultFilingVarianceDesk(
                store,
                DefaultFilingVarianceRules.defaultDefaultFilingVarianceValidator(),
                clock,
                new ArrayList<>(),
                DefaultFilingVarianceEngines.defaultDefaultFilingVarianceEngine(flags));
    }
}

package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingBundleWorkflows {
    private FilingBundleWorkflows() {}

    public static FilingBundleCoordinator newFilingBundleCoordinator(FilingBundleStore store, Clock clock) {
        return new FilingBundleCoordinator(
                store,
                FilingBundleRules.defaultFilingBundleValidator(),
                clock,
                new ArrayList<>(),
                FilingBundleEngines.defaultFilingBundleEngine());
    }
}

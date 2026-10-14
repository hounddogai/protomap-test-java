package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PeriodCloseManifestWorkflows {
    private PeriodCloseManifestWorkflows() {}

    public static PeriodCloseManifestService newPeriodCloseManifestService(PeriodCloseManifestStore store, Clock clock, Registry flags) {
        return new PeriodCloseManifestService(
                store,
                PeriodCloseManifestRules.defaultPeriodCloseManifestValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseManifestEngines.defaultPeriodCloseManifestEngine(flags));
    }
}

package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CapitalCallManifestWorkflows {
    private CapitalCallManifestWorkflows() {}

    public static CapitalCallManifestDesk newCapitalCallManifestDesk(CapitalCallManifestStore store, Clock clock, Registry flags) {
        return new CapitalCallManifestDesk(
                store,
                CapitalCallManifestRules.defaultCapitalCallManifestValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallManifestEngines.defaultCapitalCallManifestEngine(flags));
    }
}

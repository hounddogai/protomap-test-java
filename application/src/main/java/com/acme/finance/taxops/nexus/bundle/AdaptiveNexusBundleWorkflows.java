package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveNexusBundleWorkflows {
    private AdaptiveNexusBundleWorkflows() {}

    public static AdaptiveNexusBundleService newAdaptiveNexusBundleService(AdaptiveNexusBundleStore store, Clock clock, Registry flags) {
        return new AdaptiveNexusBundleService(
                store,
                AdaptiveNexusBundleRules.defaultAdaptiveNexusBundleValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveNexusBundleEngines.defaultAdaptiveNexusBundleEngine(flags));
    }
}

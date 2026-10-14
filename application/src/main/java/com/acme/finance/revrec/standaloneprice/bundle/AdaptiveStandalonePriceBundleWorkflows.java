package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveStandalonePriceBundleWorkflows {
    private AdaptiveStandalonePriceBundleWorkflows() {}

    public static AdaptiveStandalonePriceBundleDesk newAdaptiveStandalonePriceBundleDesk(AdaptiveStandalonePriceBundleStore store, Clock clock, Registry flags) {
        return new AdaptiveStandalonePriceBundleDesk(
                store,
                AdaptiveStandalonePriceBundleRules.defaultAdaptiveStandalonePriceBundleValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveStandalonePriceBundleEngines.defaultAdaptiveStandalonePriceBundleEngine(flags));
    }
}

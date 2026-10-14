package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveStandalonePriceWindowWorkflows {
    private AdaptiveStandalonePriceWindowWorkflows() {}

    public static AdaptiveStandalonePriceWindowWorkflow newAdaptiveStandalonePriceWindowWorkflow(AdaptiveStandalonePriceWindowStore store, Clock clock) {
        return new AdaptiveStandalonePriceWindowWorkflow(
                store,
                AdaptiveStandalonePriceWindowRules.defaultAdaptiveStandalonePriceWindowValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveStandalonePriceWindowEngines.defaultAdaptiveStandalonePriceWindowEngine());
    }
}

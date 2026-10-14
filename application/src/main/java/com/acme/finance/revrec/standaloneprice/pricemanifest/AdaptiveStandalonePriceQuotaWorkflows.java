package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveStandalonePriceQuotaWorkflows {
    private AdaptiveStandalonePriceQuotaWorkflows() {}

    public static AdaptiveStandalonePriceQuotaWorkflow newAdaptiveStandalonePriceQuotaWorkflow(AdaptiveStandalonePriceQuotaStore store, Clock clock) {
        return new AdaptiveStandalonePriceQuotaWorkflow(
                store,
                AdaptiveStandalonePriceQuotaRules.defaultAdaptiveStandalonePriceQuotaValidator(),
                clock,
                new ArrayList<>());
    }
}

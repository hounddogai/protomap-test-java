package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryStandalonePriceRequestWorkflows {
    private PrimaryStandalonePriceRequestWorkflows() {}

    public static PrimaryStandalonePriceRequestService newPrimaryStandalonePriceRequestService(PrimaryStandalonePriceRequestStore store, Clock clock) {
        return new PrimaryStandalonePriceRequestService(
                store,
                PrimaryStandalonePriceRequestRules.defaultPrimaryStandalonePriceRequestValidator(),
                clock,
                new ArrayList<>());
    }
}

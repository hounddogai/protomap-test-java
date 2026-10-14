package com.acme.finance.revrec.standaloneprice.pricequota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryStandalonePriceReviewWorkflows {
    private PrimaryStandalonePriceReviewWorkflows() {}

    public static PrimaryStandalonePriceReviewWorkflow newPrimaryStandalonePriceReviewWorkflow(PrimaryStandalonePriceReviewStore store, Clock clock) {
        return new PrimaryStandalonePriceReviewWorkflow(
                store,
                PrimaryStandalonePriceReviewRules.defaultPrimaryStandalonePriceReviewValidator(),
                clock,
                new ArrayList<>());
    }
}

package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StandalonePriceClaimWorkflows {
    private StandalonePriceClaimWorkflows() {}

    public static StandalonePriceClaimDesk newStandalonePriceClaimDesk(StandalonePriceClaimStore store, Clock clock) {
        return new StandalonePriceClaimDesk(
                store,
                StandalonePriceClaimRules.defaultStandalonePriceClaimValidator(),
                clock,
                new ArrayList<>());
    }
}

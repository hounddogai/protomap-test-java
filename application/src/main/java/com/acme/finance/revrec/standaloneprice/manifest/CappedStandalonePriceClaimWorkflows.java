package com.acme.finance.revrec.standaloneprice.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedStandalonePriceClaimWorkflows {
    private CappedStandalonePriceClaimWorkflows() {}

    public static CappedStandalonePriceClaimCoordinator newCappedStandalonePriceClaimCoordinator(CappedStandalonePriceClaimStore store, Clock clock) {
        return new CappedStandalonePriceClaimCoordinator(
                store,
                CappedStandalonePriceClaimRules.defaultCappedStandalonePriceClaimValidator(),
                clock,
                new ArrayList<>());
    }
}

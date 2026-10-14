package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CollateralEntryWorkflows {
    private CollateralEntryWorkflows() {}

    public static CollateralEntryManager newCollateralEntryManager(CollateralEntryStore store, Clock clock) {
        return new CollateralEntryManager(
                store,
                CollateralEntryRules.defaultCollateralEntryValidator(),
                clock,
                new ArrayList<>());
    }
}

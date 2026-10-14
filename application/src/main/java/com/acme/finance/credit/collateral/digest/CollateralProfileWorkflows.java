package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CollateralProfileWorkflows {
    private CollateralProfileWorkflows() {}

    public static CollateralProfileManager newCollateralProfileManager(CollateralProfileStore store, Clock clock) {
        return new CollateralProfileManager(
                store,
                CollateralProfileRules.defaultCollateralProfileValidator(),
                clock,
                new ArrayList<>());
    }
}

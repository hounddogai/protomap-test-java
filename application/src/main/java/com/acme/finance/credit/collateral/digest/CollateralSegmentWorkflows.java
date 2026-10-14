package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CollateralSegmentWorkflows {
    private CollateralSegmentWorkflows() {}

    public static CollateralSegmentDesk newCollateralSegmentDesk(CollateralSegmentStore store, Clock clock) {
        return new CollateralSegmentDesk(
                store,
                CollateralSegmentRules.defaultCollateralSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}

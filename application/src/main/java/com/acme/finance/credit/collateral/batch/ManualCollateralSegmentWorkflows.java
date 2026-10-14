package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualCollateralSegmentWorkflows {
    private ManualCollateralSegmentWorkflows() {}

    public static ManualCollateralSegmentDesk newManualCollateralSegmentDesk(ManualCollateralSegmentStore store, Clock clock) {
        return new ManualCollateralSegmentDesk(
                store,
                ManualCollateralSegmentRules.defaultManualCollateralSegmentValidator(),
                clock,
                new ArrayList<>(),
                ManualCollateralSegmentEngines.defaultManualCollateralSegmentEngine());
    }
}

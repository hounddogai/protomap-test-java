package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalCollateralTargetWorkflows {
    private RegionalCollateralTargetWorkflows() {}

    public static RegionalCollateralTargetDesk newRegionalCollateralTargetDesk(RegionalCollateralTargetStore store, Clock clock) {
        return new RegionalCollateralTargetDesk(
                store,
                RegionalCollateralTargetRules.defaultRegionalCollateralTargetValidator(),
                clock,
                new ArrayList<>());
    }
}

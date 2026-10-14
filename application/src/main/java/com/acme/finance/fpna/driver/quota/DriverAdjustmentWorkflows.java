package com.acme.finance.fpna.driver.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DriverAdjustmentWorkflows {
    private DriverAdjustmentWorkflows() {}

    public static DriverAdjustmentDesk newDriverAdjustmentDesk(DriverAdjustmentStore store, Clock clock) {
        return new DriverAdjustmentDesk(
                store,
                DriverAdjustmentRules.defaultDriverAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                DriverAdjustmentEngines.defaultDriverAdjustmentEngine());
    }
}

package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingScheduleWorkflows {
    private WithholdingScheduleWorkflows() {}

    public static WithholdingScheduleCoordinator newWithholdingScheduleCoordinator(WithholdingScheduleStore store, Clock clock) {
        return new WithholdingScheduleCoordinator(
                store,
                WithholdingScheduleRules.defaultWithholdingScheduleValidator(),
                clock,
                new ArrayList<>(),
                WithholdingScheduleEngines.defaultWithholdingScheduleEngine());
    }
}

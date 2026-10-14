package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualPlanVersionReservationWorkflows {
    private ManualPlanVersionReservationWorkflows() {}

    public static ManualPlanVersionReservationWorkflow newManualPlanVersionReservationWorkflow(ManualPlanVersionReservationStore store, Clock clock) {
        return new ManualPlanVersionReservationWorkflow(
                store,
                ManualPlanVersionReservationRules.defaultManualPlanVersionReservationValidator(),
                clock,
                new ArrayList<>());
    }
}

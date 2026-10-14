package com.acme.finance.taxops.withholding.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingReservationWorkflows {
    private WithholdingReservationWorkflows() {}

    public static WithholdingReservationWorkflow newWithholdingReservationWorkflow(WithholdingReservationStore store, Clock clock) {
        return new WithholdingReservationWorkflow(
                store,
                WithholdingReservationRules.defaultWithholdingReservationValidator(),
                clock,
                new ArrayList<>(),
                WithholdingReservationEngines.defaultWithholdingReservationEngine());
    }
}

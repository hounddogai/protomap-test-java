package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ExposureReservationWorkflows {
    private ExposureReservationWorkflows() {}

    public static ExposureReservationWorkflow newExposureReservationWorkflow(ExposureReservationStore store, Clock clock, Registry flags) {
        return new ExposureReservationWorkflow(
                store,
                ExposureReservationRules.defaultExposureReservationValidator(),
                clock,
                new ArrayList<>(),
                ExposureReservationEngines.defaultExposureReservationEngine(flags));
    }
}

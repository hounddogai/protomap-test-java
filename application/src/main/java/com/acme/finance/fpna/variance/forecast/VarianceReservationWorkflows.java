package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VarianceReservationWorkflows {
    private VarianceReservationWorkflows() {}

    public static VarianceReservationDesk newVarianceReservationDesk(VarianceReservationStore store, Clock clock, Registry flags) {
        return new VarianceReservationDesk(
                store,
                VarianceReservationRules.defaultVarianceReservationValidator(),
                clock,
                new ArrayList<>(),
                VarianceReservationEngines.defaultVarianceReservationEngine(flags));
    }
}

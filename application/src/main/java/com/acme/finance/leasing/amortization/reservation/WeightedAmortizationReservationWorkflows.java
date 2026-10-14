package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedAmortizationReservationWorkflows {
    private WeightedAmortizationReservationWorkflows() {}

    public static WeightedAmortizationReservationService newWeightedAmortizationReservationService(WeightedAmortizationReservationStore store, Clock clock, Registry flags) {
        return new WeightedAmortizationReservationService(
                store,
                WeightedAmortizationReservationRules.defaultWeightedAmortizationReservationValidator(),
                clock,
                new ArrayList<>(),
                WeightedAmortizationReservationEngines.defaultWeightedAmortizationReservationEngine(flags));
    }
}

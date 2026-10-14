package com.acme.finance.investor.fund.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedFundReservationWorkflows {
    private WeightedFundReservationWorkflows() {}

    public static WeightedFundReservationService newWeightedFundReservationService(WeightedFundReservationStore store, Clock clock, Registry flags) {
        return new WeightedFundReservationService(
                store,
                WeightedFundReservationRules.defaultWeightedFundReservationValidator(),
                clock,
                new ArrayList<>(),
                WeightedFundReservationEngines.defaultWeightedFundReservationEngine(flags));
    }
}

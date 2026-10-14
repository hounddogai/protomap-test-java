package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalCapitalCallReservationWorkflows {
    private SeasonalCapitalCallReservationWorkflows() {}

    public static SeasonalCapitalCallReservationDesk newSeasonalCapitalCallReservationDesk(SeasonalCapitalCallReservationStore store, Clock clock, Registry flags) {
        return new SeasonalCapitalCallReservationDesk(
                store,
                SeasonalCapitalCallReservationRules.defaultSeasonalCapitalCallReservationValidator(),
                clock,
                new ArrayList<>(),
                SeasonalCapitalCallReservationEngines.defaultSeasonalCapitalCallReservationEngine(flags));
    }
}

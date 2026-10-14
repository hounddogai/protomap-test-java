package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalFundReservationWorkflows {
    private RegionalFundReservationWorkflows() {}

    public static RegionalFundReservationService newRegionalFundReservationService(RegionalFundReservationStore store, Clock clock, Registry flags) {
        return new RegionalFundReservationService(
                store,
                RegionalFundReservationRules.defaultRegionalFundReservationValidator(),
                clock,
                new ArrayList<>(),
                RegionalFundReservationEngines.defaultRegionalFundReservationEngine(flags));
    }
}

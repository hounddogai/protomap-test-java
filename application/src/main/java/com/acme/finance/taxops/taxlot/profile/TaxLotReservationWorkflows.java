package com.acme.finance.taxops.taxlot.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxLotReservationWorkflows {
    private TaxLotReservationWorkflows() {}

    public static TaxLotReservationDesk newTaxLotReservationDesk(TaxLotReservationStore store, Clock clock) {
        return new TaxLotReservationDesk(
                store,
                TaxLotReservationRules.defaultTaxLotReservationValidator(),
                clock,
                new ArrayList<>(),
                TaxLotReservationEngines.defaultTaxLotReservationEngine());
    }
}

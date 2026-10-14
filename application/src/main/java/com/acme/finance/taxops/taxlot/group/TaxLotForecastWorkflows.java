package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxLotForecastWorkflows {
    private TaxLotForecastWorkflows() {}

    public static TaxLotForecastDesk newTaxLotForecastDesk(TaxLotForecastStore store, Clock clock) {
        return new TaxLotForecastDesk(
                store,
                TaxLotForecastRules.defaultTaxLotForecastValidator(),
                clock,
                new ArrayList<>(),
                TaxLotForecastEngines.defaultTaxLotForecastEngine());
    }
}

package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TaxLotBaselineWorkflows {
    private TaxLotBaselineWorkflows() {}

    public static TaxLotBaselineManager newTaxLotBaselineManager(TaxLotBaselineStore store, Clock clock, Registry flags) {
        return new TaxLotBaselineManager(
                store,
                TaxLotBaselineRules.defaultTaxLotBaselineValidator(),
                clock,
                new ArrayList<>(),
                TaxLotBaselineEngines.defaultTaxLotBaselineEngine(flags));
    }
}

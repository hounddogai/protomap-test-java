package com.acme.finance.taxops.taxreturn.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnBaselineWorkflows {
    private TaxReturnBaselineWorkflows() {}

    public static TaxReturnBaselineManager newTaxReturnBaselineManager(TaxReturnBaselineStore store, Clock clock) {
        return new TaxReturnBaselineManager(
                store,
                TaxReturnBaselineRules.defaultTaxReturnBaselineValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnBaselineEngines.defaultTaxReturnBaselineEngine());
    }
}

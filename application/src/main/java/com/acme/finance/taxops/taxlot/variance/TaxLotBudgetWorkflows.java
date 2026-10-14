package com.acme.finance.taxops.taxlot.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxLotBudgetWorkflows {
    private TaxLotBudgetWorkflows() {}

    public static TaxLotBudgetManager newTaxLotBudgetManager(TaxLotBudgetStore store, Clock clock) {
        return new TaxLotBudgetManager(
                store,
                TaxLotBudgetRules.defaultTaxLotBudgetValidator(),
                clock,
                new ArrayList<>(),
                TaxLotBudgetEngines.defaultTaxLotBudgetEngine());
    }
}

package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackTaxLotBudgetWorkflows {
    private FallbackTaxLotBudgetWorkflows() {}

    public static FallbackTaxLotBudgetDesk newFallbackTaxLotBudgetDesk(FallbackTaxLotBudgetStore store, Clock clock, Registry flags) {
        return new FallbackTaxLotBudgetDesk(
                store,
                FallbackTaxLotBudgetRules.defaultFallbackTaxLotBudgetValidator(),
                clock,
                new ArrayList<>(),
                FallbackTaxLotBudgetEngines.defaultFallbackTaxLotBudgetEngine(flags));
    }
}

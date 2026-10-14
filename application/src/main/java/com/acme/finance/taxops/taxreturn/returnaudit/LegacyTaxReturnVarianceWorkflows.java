package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyTaxReturnVarianceWorkflows {
    private LegacyTaxReturnVarianceWorkflows() {}

    public static LegacyTaxReturnVarianceCoordinator newLegacyTaxReturnVarianceCoordinator(LegacyTaxReturnVarianceStore store, Clock clock) {
        return new LegacyTaxReturnVarianceCoordinator(
                store,
                LegacyTaxReturnVarianceRules.defaultLegacyTaxReturnVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}

package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyCapitalCallVarianceWorkflows {
    private LegacyCapitalCallVarianceWorkflows() {}

    public static LegacyCapitalCallVarianceService newLegacyCapitalCallVarianceService(LegacyCapitalCallVarianceStore store, Clock clock, Registry flags) {
        return new LegacyCapitalCallVarianceService(
                store,
                LegacyCapitalCallVarianceRules.defaultLegacyCapitalCallVarianceValidator(),
                clock,
                new ArrayList<>(),
                LegacyCapitalCallVarianceEngines.defaultLegacyCapitalCallVarianceEngine(flags));
    }
}

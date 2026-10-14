package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedCapitalCallTierWorkflows {
    private WeightedCapitalCallTierWorkflows() {}

    public static WeightedCapitalCallTierDesk newWeightedCapitalCallTierDesk(WeightedCapitalCallTierStore store, Clock clock) {
        return new WeightedCapitalCallTierDesk(
                store,
                WeightedCapitalCallTierRules.defaultWeightedCapitalCallTierValidator(),
                clock,
                new ArrayList<>(),
                WeightedCapitalCallTierEngines.defaultWeightedCapitalCallTierEngine());
    }
}

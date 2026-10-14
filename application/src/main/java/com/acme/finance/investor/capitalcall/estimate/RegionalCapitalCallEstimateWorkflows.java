package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalCapitalCallEstimateWorkflows {
    private RegionalCapitalCallEstimateWorkflows() {}

    public static RegionalCapitalCallEstimateService newRegionalCapitalCallEstimateService(RegionalCapitalCallEstimateStore store, Clock clock) {
        return new RegionalCapitalCallEstimateService(
                store,
                RegionalCapitalCallEstimateRules.defaultRegionalCapitalCallEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}

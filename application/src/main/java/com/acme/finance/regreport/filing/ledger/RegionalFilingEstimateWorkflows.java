package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalFilingEstimateWorkflows {
    private RegionalFilingEstimateWorkflows() {}

    public static RegionalFilingEstimateCoordinator newRegionalFilingEstimateCoordinator(RegionalFilingEstimateStore store, Clock clock, Registry flags) {
        return new RegionalFilingEstimateCoordinator(
                store,
                RegionalFilingEstimateRules.defaultRegionalFilingEstimateValidator(),
                clock,
                new ArrayList<>(),
                RegionalFilingEstimateEngines.defaultRegionalFilingEstimateEngine(flags));
    }
}

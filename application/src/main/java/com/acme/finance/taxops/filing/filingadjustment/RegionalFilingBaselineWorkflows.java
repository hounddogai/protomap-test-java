package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalFilingBaselineWorkflows {
    private RegionalFilingBaselineWorkflows() {}

    public static RegionalFilingBaselineManager newRegionalFilingBaselineManager(RegionalFilingBaselineStore store, Clock clock, Registry flags) {
        return new RegionalFilingBaselineManager(
                store,
                RegionalFilingBaselineRules.defaultRegionalFilingBaselineValidator(),
                clock,
                new ArrayList<>(),
                RegionalFilingBaselineEngines.defaultRegionalFilingBaselineEngine(flags));
    }
}

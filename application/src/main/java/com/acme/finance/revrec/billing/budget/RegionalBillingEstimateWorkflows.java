package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalBillingEstimateWorkflows {
    private RegionalBillingEstimateWorkflows() {}

    public static RegionalBillingEstimateWorkflow newRegionalBillingEstimateWorkflow(RegionalBillingEstimateStore store, Clock clock) {
        return new RegionalBillingEstimateWorkflow(
                store,
                RegionalBillingEstimateRules.defaultRegionalBillingEstimateValidator(),
                clock,
                new ArrayList<>(),
                RegionalBillingEstimateEngines.defaultRegionalBillingEstimateEngine());
    }
}

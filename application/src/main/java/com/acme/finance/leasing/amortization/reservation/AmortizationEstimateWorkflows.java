package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationEstimateWorkflows {
    private AmortizationEstimateWorkflows() {}

    public static AmortizationEstimateWorkflow newAmortizationEstimateWorkflow(AmortizationEstimateStore store, Clock clock) {
        return new AmortizationEstimateWorkflow(
                store,
                AmortizationEstimateRules.defaultAmortizationEstimateValidator(),
                clock,
                new ArrayList<>(),
                AmortizationEstimateEngines.defaultAmortizationEstimateEngine());
    }
}

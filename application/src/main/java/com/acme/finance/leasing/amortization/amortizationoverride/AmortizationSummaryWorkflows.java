package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationSummaryWorkflows {
    private AmortizationSummaryWorkflows() {}

    public static AmortizationSummaryCoordinator newAmortizationSummaryCoordinator(AmortizationSummaryStore store, Clock clock) {
        return new AmortizationSummaryCoordinator(
                store,
                AmortizationSummaryRules.defaultAmortizationSummaryValidator(),
                clock,
                new ArrayList<>(),
                AmortizationSummaryEngines.defaultAmortizationSummaryEngine());
    }
}

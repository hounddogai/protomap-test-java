package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationMilestoneWorkflows {
    private AmortizationMilestoneWorkflows() {}

    public static AmortizationMilestoneService newAmortizationMilestoneService(AmortizationMilestoneStore store, Clock clock) {
        return new AmortizationMilestoneService(
                store,
                AmortizationMilestoneRules.defaultAmortizationMilestoneValidator(),
                clock,
                new ArrayList<>());
    }
}

package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationAllocationWorkflows {
    private AmortizationAllocationWorkflows() {}

    public static AmortizationAllocationService newAmortizationAllocationService(AmortizationAllocationStore store, Clock clock) {
        return new AmortizationAllocationService(
                store,
                AmortizationAllocationRules.defaultAmortizationAllocationValidator(),
                clock,
                new ArrayList<>(),
                AmortizationAllocationEngines.defaultAmortizationAllocationEngine());
    }
}

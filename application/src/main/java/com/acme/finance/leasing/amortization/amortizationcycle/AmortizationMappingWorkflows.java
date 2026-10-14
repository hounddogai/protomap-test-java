package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationMappingWorkflows {
    private AmortizationMappingWorkflows() {}

    public static AmortizationMappingDesk newAmortizationMappingDesk(AmortizationMappingStore store, Clock clock) {
        return new AmortizationMappingDesk(
                store,
                AmortizationMappingRules.defaultAmortizationMappingValidator(),
                clock,
                new ArrayList<>());
    }
}

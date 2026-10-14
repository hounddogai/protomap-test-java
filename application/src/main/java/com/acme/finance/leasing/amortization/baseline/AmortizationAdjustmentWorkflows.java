package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationAdjustmentWorkflows {
    private AmortizationAdjustmentWorkflows() {}

    public static AmortizationAdjustmentManager newAmortizationAdjustmentManager(AmortizationAdjustmentStore store, Clock clock) {
        return new AmortizationAdjustmentManager(
                store,
                AmortizationAdjustmentRules.defaultAmortizationAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}

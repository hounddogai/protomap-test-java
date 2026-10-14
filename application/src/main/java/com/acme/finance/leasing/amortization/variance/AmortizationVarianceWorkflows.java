package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationVarianceWorkflows {
    private AmortizationVarianceWorkflows() {}

    public static AmortizationVarianceManager newAmortizationVarianceManager(AmortizationVarianceStore store, Clock clock) {
        return new AmortizationVarianceManager(
                store,
                AmortizationVarianceRules.defaultAmortizationVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}

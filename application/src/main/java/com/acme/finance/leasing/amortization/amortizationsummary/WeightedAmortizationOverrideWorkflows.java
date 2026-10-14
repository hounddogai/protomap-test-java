package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedAmortizationOverrideWorkflows {
    private WeightedAmortizationOverrideWorkflows() {}

    public static WeightedAmortizationOverrideCoordinator newWeightedAmortizationOverrideCoordinator(WeightedAmortizationOverrideStore store, Clock clock) {
        return new WeightedAmortizationOverrideCoordinator(
                store,
                WeightedAmortizationOverrideRules.defaultWeightedAmortizationOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}

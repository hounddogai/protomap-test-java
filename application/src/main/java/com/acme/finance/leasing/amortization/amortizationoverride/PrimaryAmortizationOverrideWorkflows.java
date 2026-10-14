package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryAmortizationOverrideWorkflows {
    private PrimaryAmortizationOverrideWorkflows() {}

    public static PrimaryAmortizationOverrideCoordinator newPrimaryAmortizationOverrideCoordinator(PrimaryAmortizationOverrideStore store, Clock clock) {
        return new PrimaryAmortizationOverrideCoordinator(
                store,
                PrimaryAmortizationOverrideRules.defaultPrimaryAmortizationOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}

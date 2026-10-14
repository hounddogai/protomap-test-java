package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AmortizationTierWorkflows {
    private AmortizationTierWorkflows() {}

    public static AmortizationTierCoordinator newAmortizationTierCoordinator(AmortizationTierStore store, Clock clock, Registry flags) {
        return new AmortizationTierCoordinator(
                store,
                AmortizationTierRules.defaultAmortizationTierValidator(),
                clock,
                new ArrayList<>(),
                AmortizationTierEngines.defaultAmortizationTierEngine(flags));
    }
}

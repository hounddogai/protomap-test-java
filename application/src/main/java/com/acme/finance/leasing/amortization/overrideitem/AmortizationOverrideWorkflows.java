package com.acme.finance.leasing.amortization.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AmortizationOverrideWorkflows {
    private AmortizationOverrideWorkflows() {}

    public static AmortizationOverrideManager newAmortizationOverrideManager(AmortizationOverrideStore store, Clock clock) {
        return new AmortizationOverrideManager(
                store,
                AmortizationOverrideRules.defaultAmortizationOverrideValidator(),
                clock,
                new ArrayList<>(),
                AmortizationOverrideEngines.defaultAmortizationOverrideEngine());
    }
}

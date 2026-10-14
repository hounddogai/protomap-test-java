package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AmortizationProfileWorkflows {
    private AmortizationProfileWorkflows() {}

    public static AmortizationProfileManager newAmortizationProfileManager(AmortizationProfileStore store, Clock clock, Registry flags) {
        return new AmortizationProfileManager(
                store,
                AmortizationProfileRules.defaultAmortizationProfileValidator(),
                clock,
                new ArrayList<>(),
                AmortizationProfileEngines.defaultAmortizationProfileEngine(flags));
    }
}

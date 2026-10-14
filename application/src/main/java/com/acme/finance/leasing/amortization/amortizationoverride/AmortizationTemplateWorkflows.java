package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AmortizationTemplateWorkflows {
    private AmortizationTemplateWorkflows() {}

    public static AmortizationTemplateCoordinator newAmortizationTemplateCoordinator(AmortizationTemplateStore store, Clock clock, Registry flags) {
        return new AmortizationTemplateCoordinator(
                store,
                AmortizationTemplateRules.defaultAmortizationTemplateValidator(),
                clock,
                new ArrayList<>(),
                AmortizationTemplateEngines.defaultAmortizationTemplateEngine(flags));
    }
}

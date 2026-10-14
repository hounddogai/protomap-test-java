package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PerformanceObligationTemplateWorkflows {
    private PerformanceObligationTemplateWorkflows() {}

    public static PerformanceObligationTemplateCoordinator newPerformanceObligationTemplateCoordinator(PerformanceObligationTemplateStore store, Clock clock, Registry flags) {
        return new PerformanceObligationTemplateCoordinator(
                store,
                PerformanceObligationTemplateRules.defaultPerformanceObligationTemplateValidator(),
                clock,
                new ArrayList<>(),
                PerformanceObligationTemplateEngines.defaultPerformanceObligationTemplateEngine(flags));
    }
}

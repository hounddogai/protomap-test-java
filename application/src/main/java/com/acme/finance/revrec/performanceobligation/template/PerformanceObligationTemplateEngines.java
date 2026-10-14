package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationTemplateEngines {
    private PerformanceObligationTemplateEngines() {}

    public static PerformanceObligationTemplateEngine defaultPerformanceObligationTemplateEngine(Registry flags) {
        return new PerformanceObligationTemplateEngine(
                new ArrayList<>(List.of(
                        new FlaggedPerformanceObligationTemplateAdjuster(flags, "performance-obligation-template-weighted", 7.8),
                        new CapPerformanceObligationTemplateAdjuster(34356.0),
                        new MinimumPerformanceObligationTemplateAdjuster(10.8),
                        new PerformanceObligationTemplateQuantityOffsetAdjuster(1.94),
                        new PercentPerformanceObligationTemplateAdjuster(18.0))),
                new ArrayList<>(),
                1.5,
                18836.4);
    }
}

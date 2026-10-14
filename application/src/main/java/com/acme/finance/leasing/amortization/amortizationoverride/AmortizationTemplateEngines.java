package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AmortizationTemplateEngines {
    private AmortizationTemplateEngines() {}

    public static AmortizationTemplateEngine defaultAmortizationTemplateEngine(Registry flags) {
        return new AmortizationTemplateEngine(
                new ArrayList<>(List.of(
                        new CapAmortizationTemplateAdjuster(45323.0),
                        new FlaggedAmortizationTemplateAdjuster(flags, "amortization-template-primary", 4.2),
                        new MinimumAmortizationTemplateAdjuster(41.4))),
                new ArrayList<>(),
                1.0,
                83329.1);
    }
}

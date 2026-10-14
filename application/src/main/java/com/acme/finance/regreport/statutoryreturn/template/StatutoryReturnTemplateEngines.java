package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnTemplateEngines {
    private StatutoryReturnTemplateEngines() {}

    public static StatutoryReturnTemplateEngine defaultStatutoryReturnTemplateEngine(Registry flags) {
        return new StatutoryReturnTemplateEngine(
                new ArrayList<>(List.of(
                        new MinimumStatutoryReturnTemplateAdjuster(8.9),
                        new FlaggedStatutoryReturnTemplateAdjuster(flags, "statutory-return-template-rolling", 9.1),
                        new StatutoryReturnTemplatePriorityOffsetAdjuster(1.66),
                        new RoundingStatutoryReturnTemplateAdjuster(1.0),
                        new CapStatutoryReturnTemplateAdjuster(3954.0),
                        new PercentStatutoryReturnTemplateAdjuster(-0.7))),
                new ArrayList<>(),
                4.8,
                5579.8);
    }
}

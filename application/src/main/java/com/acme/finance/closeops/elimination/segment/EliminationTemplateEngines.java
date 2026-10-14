package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public final class EliminationTemplateEngines {
    private EliminationTemplateEngines() {}

    public static EliminationTemplateEngine defaultEliminationTemplateEngine() {
        return new EliminationTemplateEngine(
                new ArrayList<>(List.of(
                        new MinimumEliminationTemplateAdjuster(31.8),
                        new RoundingEliminationTemplateAdjuster(0.25),
                        new EliminationTemplateBudgetOffsetAdjuster(1.69))),
                new ArrayList<>(),
                4.4,
                79875.1);
    }
}

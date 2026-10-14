package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public final class FallbackEliminationCycleRules {
    private FallbackEliminationCycleRules() {}

    public static FallbackEliminationCycleValidator defaultFallbackEliminationCycleValidator() {
        return new FallbackEliminationCycleValidator(
                new ArrayList<>(List.of(
                        new FallbackEliminationCycleCodePrefixRule("OPS"),
                        new FallbackEliminationCycleContactEmailLengthRule(120),
                        new FallbackEliminationCycleRequiredFiscalPeriodRule("fallback elimination cycle needs an entry"),
                        new FallbackEliminationCycleRequiredContactEmailRule("fallback elimination cycle needs a value"),
                        new FallbackEliminationCycleNameLengthRule(32),
                        new FallbackEliminationCycleCostRangeRule(3.3, 2138.8))));
    }
}

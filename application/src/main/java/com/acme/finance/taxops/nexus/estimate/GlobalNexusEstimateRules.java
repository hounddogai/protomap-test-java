package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public final class GlobalNexusEstimateRules {
    private GlobalNexusEstimateRules() {}

    public static GlobalNexusEstimateValidator defaultGlobalNexusEstimateValidator() {
        return new GlobalNexusEstimateValidator(
                new ArrayList<>(List.of(
                        new GlobalNexusEstimateNameLengthRule(120),
                        new GlobalNexusEstimateRegionLengthRule(64),
                        new GlobalNexusEstimateTitleLengthRule(64),
                        new GlobalNexusEstimateCodeLengthRule(80),
                        new GlobalNexusEstimateRequiredCodeRule("global nexus estimate needs this field"),
                        new GlobalNexusEstimateRequiredRegionRule("global nexus estimate needs a value"))));
    }
}

package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationPlanRules {
    private ConsolidationPlanRules() {}

    public static ConsolidationPlanValidator defaultConsolidationPlanValidator() {
        return new ConsolidationPlanValidator(
                new ArrayList<>(List.of(
                        new ConsolidationPlanRequiredCodeRule("consolidation plan needs an entry"),
                        new ConsolidationPlanAllowedCodeRule(new ArrayList<>(List.of("pending", "adaptive", "weighted"))),
                        new ConsolidationPlanStartsAtRangeRule(255, 255),
                        new ConsolidationPlanRegionLengthRule(86400),
                        new ConsolidationPlanRequiredExternalRefRule("consolidation plan needs a value"))));
    }
}

package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationMappingRules {
    private ConsolidationMappingRules() {}

    public static ConsolidationMappingValidator defaultConsolidationMappingValidator() {
        return new ConsolidationMappingValidator(
                new ArrayList<>(List.of(
                        new ConsolidationMappingNameLengthRule(16),
                        new ConsolidationMappingCodePrefixRule("OPS"),
                        new ConsolidationMappingCodeLengthRule(255),
                        new ConsolidationMappingGraceDaysRangeRule(255, 86400))));
    }
}

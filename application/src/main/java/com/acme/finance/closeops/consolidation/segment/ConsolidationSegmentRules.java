package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationSegmentRules {
    private ConsolidationSegmentRules() {}

    public static ConsolidationSegmentValidator defaultConsolidationSegmentValidator() {
        return new ConsolidationSegmentValidator(
                new ArrayList<>(List.of(
                        new ConsolidationSegmentRequiredCodeRule("consolidation segment needs a value"),
                        new ConsolidationSegmentSummaryLengthRule(1000),
                        new ConsolidationSegmentCodeLengthRule(120),
                        new ConsolidationSegmentAllowedNameRule(new ArrayList<>(List.of("regional", "capped"))))));
    }
}

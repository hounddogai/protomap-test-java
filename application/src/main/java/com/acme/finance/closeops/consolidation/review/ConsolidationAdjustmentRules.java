package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationAdjustmentRules {
    private ConsolidationAdjustmentRules() {}

    public static ConsolidationAdjustmentValidator defaultConsolidationAdjustmentValidator() {
        return new ConsolidationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ConsolidationAdjustmentQuantityRangeRule(1000, 3600),
                        new ConsolidationAdjustmentRequiredTitleRule("consolidation adjustment needs an entry"),
                        new ConsolidationAdjustmentCodeLengthRule(1000),
                        new ConsolidationAdjustmentDurationMinutesRangeRule(16, 16),
                        new ConsolidationAdjustmentTitleLengthRule(32))));
    }
}

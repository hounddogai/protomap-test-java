package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public final class BatchedConsolidationTargetRules {
    private BatchedConsolidationTargetRules() {}

    public static BatchedConsolidationTargetValidator defaultBatchedConsolidationTargetValidator() {
        return new BatchedConsolidationTargetValidator(
                new ArrayList<>(List.of(
                        new BatchedConsolidationTargetRequiredTitleRule("batched consolidation target needs a value"),
                        new BatchedConsolidationTargetTaxRateRangeRule(8.7, 626.3),
                        new BatchedConsolidationTargetExpiresAtRangeRule(255, 1000),
                        new BatchedConsolidationTargetCodeLengthRule(255),
                        new BatchedConsolidationTargetRequiredCodeRule("batched consolidation target needs an entry"),
                        new BatchedConsolidationTargetGraceDaysRangeRule(255, 3600))));
    }
}

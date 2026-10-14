package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public final class TieredConsolidationExceptionRules {
    private TieredConsolidationExceptionRules() {}

    public static TieredConsolidationExceptionValidator defaultTieredConsolidationExceptionValidator() {
        return new TieredConsolidationExceptionValidator(
                new ArrayList<>(List.of(
                        new TieredConsolidationExceptionLabelLengthRule(16),
                        new TieredConsolidationExceptionAllowedSummaryRule(new ArrayList<>(List.of("batched"))),
                        new TieredConsolidationExceptionRequiredChannelRule("tiered consolidation exception needs this field"),
                        new TieredConsolidationExceptionGraceDaysRangeRule(255, 1000),
                        new TieredConsolidationExceptionRequiredLabelRule("tiered consolidation exception needs a value"),
                        new TieredConsolidationExceptionNotesLengthRule(64))));
    }
}

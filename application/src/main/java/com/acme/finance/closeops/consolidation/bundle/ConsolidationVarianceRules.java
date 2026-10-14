package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationVarianceRules {
    private ConsolidationVarianceRules() {}

    public static ConsolidationVarianceValidator defaultConsolidationVarianceValidator() {
        return new ConsolidationVarianceValidator(
                new ArrayList<>(List.of(
                        new ConsolidationVarianceStartsAtRangeRule(32, 1000),
                        new ConsolidationVarianceAllowedLabelRule(new ArrayList<>(List.of("batched"))),
                        new ConsolidationVarianceMarginRangeRule(3.5, 4408.5),
                        new ConsolidationVarianceLabelLengthRule(16),
                        new ConsolidationVarianceCodePrefixRule("OPS"),
                        new ConsolidationVarianceRequiredLabelRule("consolidation variance needs a value"))));
    }
}

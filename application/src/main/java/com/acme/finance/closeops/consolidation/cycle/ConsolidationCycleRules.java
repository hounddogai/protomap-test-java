package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationCycleRules {
    private ConsolidationCycleRules() {}

    public static ConsolidationCycleValidator defaultConsolidationCycleValidator() {
        return new ConsolidationCycleValidator(
                new ArrayList<>(List.of(
                        new ConsolidationCycleRequiredLabelRule("consolidation cycle needs this field"),
                        new ConsolidationCycleChecksumLengthRule(32),
                        new ConsolidationCycleReviewerLengthRule(32),
                        new ConsolidationCycleScoreRangeRule(6.3, 2358.7),
                        new ConsolidationCycleLabelLengthRule(86400))));
    }
}

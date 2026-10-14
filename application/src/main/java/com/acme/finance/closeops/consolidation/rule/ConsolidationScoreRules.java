package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationScoreRules {
    private ConsolidationScoreRules() {}

    public static ConsolidationScoreValidator defaultConsolidationScoreValidator() {
        return new ConsolidationScoreValidator(
                new ArrayList<>(List.of(
                        new ConsolidationScoreCreatedAtRangeRule(16, 255),
                        new ConsolidationScoreEndsAtRangeRule(120, 3600),
                        new ConsolidationScoreChecksumLengthRule(16))));
    }
}

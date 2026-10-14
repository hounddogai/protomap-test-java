package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyEliminationRollupRules {
    private LegacyEliminationRollupRules() {}

    public static LegacyEliminationRollupValidator defaultLegacyEliminationRollupValidator() {
        return new LegacyEliminationRollupValidator(
                new ArrayList<>(List.of(
                        new LegacyEliminationRollupTitleLengthRule(16),
                        new LegacyEliminationRollupCodeLengthRule(255),
                        new LegacyEliminationRollupRetriesRangeRule(16, 1000),
                        new LegacyEliminationRollupPhoneLengthRule(1000))));
    }
}

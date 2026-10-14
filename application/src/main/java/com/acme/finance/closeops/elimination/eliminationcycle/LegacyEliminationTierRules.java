package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public final class LegacyEliminationTierRules {
    private LegacyEliminationTierRules() {}

    public static LegacyEliminationTierValidator defaultLegacyEliminationTierValidator() {
        return new LegacyEliminationTierValidator(
                new ArrayList<>(List.of(
                        new LegacyEliminationTierCodeLengthRule(80),
                        new LegacyEliminationTierSequenceRangeRule(120, 3600),
                        new LegacyEliminationTierRequiredCodeRule("legacy elimination tier needs a value"),
                        new LegacyEliminationTierPinnedGuardRule(16),
                        new LegacyEliminationTierNameLengthRule(80))));
    }
}

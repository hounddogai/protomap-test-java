package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.List;

public final class EliminationDigestRules {
    private EliminationDigestRules() {}

    public static EliminationDigestValidator defaultEliminationDigestValidator() {
        return new EliminationDigestValidator(
                new ArrayList<>(List.of(
                        new EliminationDigestDurationMinutesRangeRule(16, 64),
                        new EliminationDigestCurrencyLengthRule(64),
                        new EliminationDigestCodePrefixRule("X"),
                        new EliminationDigestRequiredCodeRule("elimination digest needs this field"))));
    }
}

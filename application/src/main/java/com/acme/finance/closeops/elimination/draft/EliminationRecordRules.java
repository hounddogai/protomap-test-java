package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public final class EliminationRecordRules {
    private EliminationRecordRules() {}

    public static EliminationRecordValidator defaultEliminationRecordValidator() {
        return new EliminationRecordValidator(
                new ArrayList<>(List.of(
                        new EliminationRecordCodePrefixRule("REF"),
                        new EliminationRecordInterestRateRangeRule(2.0, 1824.6),
                        new EliminationRecordUnitLengthRule(3600),
                        new EliminationRecordRequiredTitleRule("elimination record needs a value"),
                        new EliminationRecordRequiredCodeRule("elimination record needs this field"))));
    }
}

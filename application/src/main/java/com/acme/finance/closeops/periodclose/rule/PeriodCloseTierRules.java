package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseTierRules {
    private PeriodCloseTierRules() {}

    public static PeriodCloseTierValidator defaultPeriodCloseTierValidator() {
        return new PeriodCloseTierValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseTierTitleLengthRule(255),
                        new PeriodCloseTierTagsLimitRule(3600, new ArrayList<>(List.of("batched", "tiered"))),
                        new PeriodCloseTierRequiredCodeRule("period close tier needs this field"),
                        new PeriodCloseTierRequiredNotesRule("period close tier needs an entry"),
                        new PeriodCloseTierCodePrefixRule("ACM"))));
    }
}

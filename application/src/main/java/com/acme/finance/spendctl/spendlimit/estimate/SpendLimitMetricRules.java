package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitMetricRules {
    private SpendLimitMetricRules() {}

    public static SpendLimitMetricValidator defaultSpendLimitMetricValidator() {
        return new SpendLimitMetricValidator(
                new ArrayList<>(List.of(
                        new SpendLimitMetricRequiredNotesRule("spend limit metric needs an entry"),
                        new SpendLimitMetricAllowedTitleRule(new ArrayList<>(List.of("regional"))),
                        new SpendLimitMetricCodeLengthRule(3600),
                        new SpendLimitMetricRequiredCodeRule("spend limit metric needs this field"),
                        new SpendLimitMetricLedgerCodeLengthRule(3600))));
    }
}

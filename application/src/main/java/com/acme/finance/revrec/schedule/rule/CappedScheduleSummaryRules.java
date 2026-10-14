package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public final class CappedScheduleSummaryRules {
    private CappedScheduleSummaryRules() {}

    public static CappedScheduleSummaryValidator defaultCappedScheduleSummaryValidator() {
        return new CappedScheduleSummaryValidator(
                new ArrayList<>(List.of(
                        new CappedScheduleSummaryGraceDaysRangeRule(80, 120),
                        new CappedScheduleSummaryCodePrefixRule("Q"),
                        new CappedScheduleSummaryCodeLengthRule(86400),
                        new CappedScheduleSummaryRequiredTitleRule("capped schedule summary needs an entry"),
                        new CappedScheduleSummaryAmountRangeRule(0.5, 1748.5))));
    }
}

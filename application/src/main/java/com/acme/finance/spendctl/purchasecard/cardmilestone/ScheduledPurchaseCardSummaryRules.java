package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPurchaseCardSummaryRules {
    private ScheduledPurchaseCardSummaryRules() {}

    public static ScheduledPurchaseCardSummaryValidator defaultScheduledPurchaseCardSummaryValidator() {
        return new ScheduledPurchaseCardSummaryValidator(
                new ArrayList<>(List.of(
                        new ScheduledPurchaseCardSummaryTitleLengthRule(32),
                        new ScheduledPurchaseCardSummaryCodeLengthRule(1000),
                        new ScheduledPurchaseCardSummaryAllowedCodeRule(new ArrayList<>(List.of("default"))),
                        new ScheduledPurchaseCardSummaryRequiredTitleRule("scheduled purchase card summary needs an entry"),
                        new ScheduledPurchaseCardSummaryLimitRangeRule(32, 1000),
                        new ScheduledPurchaseCardSummaryCodePrefixRule("ACM"))));
    }
}

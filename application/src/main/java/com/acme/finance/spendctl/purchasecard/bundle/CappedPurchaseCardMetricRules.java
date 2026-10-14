package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public final class CappedPurchaseCardMetricRules {
    private CappedPurchaseCardMetricRules() {}

    public static CappedPurchaseCardMetricValidator defaultCappedPurchaseCardMetricValidator() {
        return new CappedPurchaseCardMetricValidator(
                new ArrayList<>(List.of(
                        new CappedPurchaseCardMetricRequiredTitleRule("capped purchase card metric needs an entry"),
                        new CappedPurchaseCardMetricRequiredSourceRule("capped purchase card metric needs an entry"),
                        new CappedPurchaseCardMetricAllowedTitleRule(new ArrayList<>(List.of("capped", "scheduled"))),
                        new CappedPurchaseCardMetricTitleLengthRule(64),
                        new CappedPurchaseCardMetricCodeLengthRule(86400))));
    }
}

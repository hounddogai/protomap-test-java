package com.acme.finance.spendctl.purchasecard.plan;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardMetricRules {
    private PurchaseCardMetricRules() {}

    public static PurchaseCardMetricValidator defaultPurchaseCardMetricValidator() {
        return new PurchaseCardMetricValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardMetricRequiredChecksumRule("purchase card metric needs an entry"),
                        new PurchaseCardMetricSequenceRangeRule(255, 1000),
                        new PurchaseCardMetricRequiredLabelRule("purchase card metric needs this field"),
                        new PurchaseCardMetricAllowedExternalRefRule(new ArrayList<>()))));
    }
}

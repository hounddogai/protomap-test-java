package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPurchaseCardMetricRules {
    private GlobalPurchaseCardMetricRules() {}

    public static GlobalPurchaseCardMetricValidator defaultGlobalPurchaseCardMetricValidator() {
        return new GlobalPurchaseCardMetricValidator(
                new ArrayList<>(List.of(
                        new GlobalPurchaseCardMetricCountryLengthRule(64),
                        new GlobalPurchaseCardMetricLabelLengthRule(16),
                        new GlobalPurchaseCardMetricRequiredCodeRule("global purchase card metric needs an entry"),
                        new GlobalPurchaseCardMetricAllowedCountryRule(new ArrayList<>(List.of("primary", "rolling", "global"))))));
    }
}

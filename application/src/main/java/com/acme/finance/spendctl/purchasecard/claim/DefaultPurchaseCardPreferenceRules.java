package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public final class DefaultPurchaseCardPreferenceRules {
    private DefaultPurchaseCardPreferenceRules() {}

    public static DefaultPurchaseCardPreferenceValidator defaultDefaultPurchaseCardPreferenceValidator() {
        return new DefaultPurchaseCardPreferenceValidator(
                new ArrayList<>(List.of(
                        new DefaultPurchaseCardPreferenceCostCenterLengthRule(64),
                        new DefaultPurchaseCardPreferenceRequiredCostCenterRule(
                                "default purchase card preference needs this field"),
                        new DefaultPurchaseCardPreferenceRequiredCodeRule("default purchase card preference needs an entry"),
                        new DefaultPurchaseCardPreferenceAllowedLabelRule(new ArrayList<>(List.of("default"))),
                        new DefaultPurchaseCardPreferenceLabelLengthRule(16),
                        new DefaultPurchaseCardPreferenceSequenceRangeRule(16, 86400))));
    }
}

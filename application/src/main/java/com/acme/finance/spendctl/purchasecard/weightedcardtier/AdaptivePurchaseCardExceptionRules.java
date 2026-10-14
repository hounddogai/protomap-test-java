package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePurchaseCardExceptionRules {
    private AdaptivePurchaseCardExceptionRules() {}

    public static AdaptivePurchaseCardExceptionValidator defaultAdaptivePurchaseCardExceptionValidator() {
        return new AdaptivePurchaseCardExceptionValidator(
                new ArrayList<>(List.of(
                        new AdaptivePurchaseCardExceptionNameLengthRule(86400),
                        new AdaptivePurchaseCardExceptionLabelLengthRule(64),
                        new AdaptivePurchaseCardExceptionRequiredContactEmailRule(
                                "adaptive purchase card exception needs a value"),
                        new AdaptivePurchaseCardExceptionThresholdRangeRule(4.0, 3322.6))));
    }
}

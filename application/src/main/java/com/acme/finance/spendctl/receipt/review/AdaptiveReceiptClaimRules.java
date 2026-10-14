package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveReceiptClaimRules {
    private AdaptiveReceiptClaimRules() {}

    public static AdaptiveReceiptClaimValidator defaultAdaptiveReceiptClaimValidator() {
        return new AdaptiveReceiptClaimValidator(
                new ArrayList<>(List.of(
                        new AdaptiveReceiptClaimRequiredExternalRefRule("adaptive receipt claim needs an entry"),
                        new AdaptiveReceiptClaimCodePrefixRule("X"),
                        new AdaptiveReceiptClaimSequenceRangeRule(64, 86400),
                        new AdaptiveReceiptClaimAllowedLabelRule(new ArrayList<>(List.of("default", "lenient"))),
                        new AdaptiveReceiptClaimLabelLengthRule(64))));
    }
}

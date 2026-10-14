package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveReceiptRequestRules {
    private AdaptiveReceiptRequestRules() {}

    public static AdaptiveReceiptRequestValidator defaultAdaptiveReceiptRequestValidator() {
        return new AdaptiveReceiptRequestValidator(
                new ArrayList<>(List.of(
                        new AdaptiveReceiptRequestCodePrefixRule("OPS"),
                        new AdaptiveReceiptRequestChecksumLengthRule(16),
                        new AdaptiveReceiptRequestCodeLengthRule(80),
                        new AdaptiveReceiptRequestTagsLimitRule(3600, new ArrayList<>(List.of("lenient"))))));
    }
}

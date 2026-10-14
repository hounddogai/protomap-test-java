package com.acme.finance.spendctl.receipt.preference;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptPreferenceRules {
    private ReceiptPreferenceRules() {}

    public static ReceiptPreferenceValidator defaultReceiptPreferenceValidator() {
        return new ReceiptPreferenceValidator(
                new ArrayList<>(List.of(
                        new ReceiptPreferenceCodeLengthRule(86400),
                        new ReceiptPreferenceCodePrefixRule("Q"),
                        new ReceiptPreferenceDurationMinutesRangeRule(80, 3600),
                        new ReceiptPreferenceTitleLengthRule(86400),
                        new ReceiptPreferenceDescriptionLengthRule(86400),
                        new ReceiptPreferenceRequiredTitleRule("receipt preference needs a value"))));
    }
}

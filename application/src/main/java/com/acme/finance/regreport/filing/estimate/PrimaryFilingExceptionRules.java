package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryFilingExceptionRules {
    private PrimaryFilingExceptionRules() {}

    public static PrimaryFilingExceptionValidator defaultPrimaryFilingExceptionValidator() {
        return new PrimaryFilingExceptionValidator(
                new ArrayList<>(List.of(
                        new PrimaryFilingExceptionRequiredChannelRule("primary filing exception needs this field"),
                        new PrimaryFilingExceptionStartsAtRangeRule(64, 80),
                        new PrimaryFilingExceptionThresholdRangeRule(0.5, 903.2),
                        new PrimaryFilingExceptionRequiredCodeRule("primary filing exception needs this field"),
                        new PrimaryFilingExceptionLabelLengthRule(16),
                        new PrimaryFilingExceptionCodePrefixRule("REF"))));
    }
}

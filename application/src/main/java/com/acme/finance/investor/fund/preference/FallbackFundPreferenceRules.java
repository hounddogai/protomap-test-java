package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;

public final class FallbackFundPreferenceRules {
    private FallbackFundPreferenceRules() {}

    public static FallbackFundPreferenceValidator defaultFallbackFundPreferenceValidator() {
        return new FallbackFundPreferenceValidator(
                new ArrayList<>(List.of(
                        new FallbackFundPreferenceRequiredDescriptionRule("fallback fund preference needs a value"),
                        new FallbackFundPreferenceCodePrefixRule("Q"),
                        new FallbackFundPreferenceOwnerIdLengthRule(32),
                        new FallbackFundPreferenceRequiredLabelRule("fallback fund preference needs a value"))));
    }
}

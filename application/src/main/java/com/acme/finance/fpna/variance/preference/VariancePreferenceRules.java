package com.acme.finance.fpna.variance.preference;

import java.util.ArrayList;
import java.util.List;

public final class VariancePreferenceRules {
    private VariancePreferenceRules() {}

    public static VariancePreferenceValidator defaultVariancePreferenceValidator() {
        return new VariancePreferenceValidator(
                new ArrayList<>(List.of(
                        new VariancePreferenceCodeLengthRule(3600),
                        new VariancePreferenceBatchSizeRangeRule(120, 255),
                        new VariancePreferenceRequiredContactEmailRule("variance preference needs this field"),
                        new VariancePreferenceRequiredCodeRule("variance preference needs a value"),
                        new VariancePreferenceCeilingRangeRule(3.3, 3434.4))));
    }
}

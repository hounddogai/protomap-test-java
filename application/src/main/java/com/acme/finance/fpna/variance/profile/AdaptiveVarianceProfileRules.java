package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveVarianceProfileRules {
    private AdaptiveVarianceProfileRules() {}

    public static AdaptiveVarianceProfileValidator defaultAdaptiveVarianceProfileValidator() {
        return new AdaptiveVarianceProfileValidator(
                new ArrayList<>(List.of(
                        new AdaptiveVarianceProfileTimezoneLengthRule(255),
                        new AdaptiveVarianceProfileRequiredNameRule("adaptive variance profile needs this field"),
                        new AdaptiveVarianceProfileCodePrefixRule("OPS"))));
    }
}

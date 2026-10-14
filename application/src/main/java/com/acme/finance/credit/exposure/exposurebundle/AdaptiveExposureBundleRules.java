package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveExposureBundleRules {
    private AdaptiveExposureBundleRules() {}

    public static AdaptiveExposureBundleValidator defaultAdaptiveExposureBundleValidator() {
        return new AdaptiveExposureBundleValidator(
                new ArrayList<>(List.of(
                        new AdaptiveExposureBundleCodePrefixRule("REF"),
                        new AdaptiveExposureBundleTitleLengthRule(255),
                        new AdaptiveExposureBundleEndsAtRangeRule(64, 80))));
    }
}

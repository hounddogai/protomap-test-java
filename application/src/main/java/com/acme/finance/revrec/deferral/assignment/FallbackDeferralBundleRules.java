package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public final class FallbackDeferralBundleRules {
    private FallbackDeferralBundleRules() {}

    public static FallbackDeferralBundleValidator defaultFallbackDeferralBundleValidator() {
        return new FallbackDeferralBundleValidator(
                new ArrayList<>(List.of(
                        new FallbackDeferralBundleCodePrefixRule("OPS"),
                        new FallbackDeferralBundleDurationMinutesRangeRule(32, 32),
                        new FallbackDeferralBundleEndsAtRangeRule(80, 1000),
                        new FallbackDeferralBundleChannelLengthRule(80),
                        new FallbackDeferralBundleRequiredChannelRule("fallback deferral bundle needs a value"))));
    }
}

package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public final class FallbackDeferralRollupRules {
    private FallbackDeferralRollupRules() {}

    public static FallbackDeferralRollupValidator defaultFallbackDeferralRollupValidator() {
        return new FallbackDeferralRollupValidator(
                new ArrayList<>(List.of(
                        new FallbackDeferralRollupExternalRefLengthRule(80),
                        new FallbackDeferralRollupRatioRangeRule(1.8, 1002.2),
                        new FallbackDeferralRollupVersionRangeRule(32, 86400),
                        new FallbackDeferralRollupCodeLengthRule(16),
                        new FallbackDeferralRollupRequiredCodeRule("fallback deferral rollup needs this field"))));
    }
}

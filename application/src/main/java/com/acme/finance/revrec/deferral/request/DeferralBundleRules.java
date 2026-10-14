package com.acme.finance.revrec.deferral.request;

import java.util.ArrayList;
import java.util.List;

public final class DeferralBundleRules {
    private DeferralBundleRules() {}

    public static DeferralBundleValidator defaultDeferralBundleValidator() {
        return new DeferralBundleValidator(
                new ArrayList<>(List.of(
                        new DeferralBundleRequiredCodeRule("deferral bundle needs an entry"),
                        new DeferralBundleAllowedCodeRule(new ArrayList<>(List.of("strict", "global", "lenient"))),
                        new DeferralBundleTimezoneLengthRule(120),
                        new DeferralBundleCodePrefixRule("Q"))));
    }
}

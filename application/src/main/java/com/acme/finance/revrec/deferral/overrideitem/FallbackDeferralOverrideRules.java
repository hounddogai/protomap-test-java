package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class FallbackDeferralOverrideRules {
    private FallbackDeferralOverrideRules() {}

    public static FallbackDeferralOverrideValidator defaultFallbackDeferralOverrideValidator() {
        return new FallbackDeferralOverrideValidator(
                new ArrayList<>(List.of(
                        new FallbackDeferralOverrideEntityCodeLengthRule(120),
                        new FallbackDeferralOverrideDurationMinutesRangeRule(64, 64),
                        new FallbackDeferralOverrideCodePrefixRule("REF"),
                        new FallbackDeferralOverrideRequiredOwnerIdRule("fallback deferral override needs an entry"),
                        new FallbackDeferralOverrideCodeLengthRule(255),
                        new FallbackDeferralOverrideNameLengthRule(86400))));
    }
}

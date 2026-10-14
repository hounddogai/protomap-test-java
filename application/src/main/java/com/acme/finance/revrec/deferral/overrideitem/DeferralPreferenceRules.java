package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class DeferralPreferenceRules {
    private DeferralPreferenceRules() {}

    public static DeferralPreferenceValidator defaultDeferralPreferenceValidator() {
        return new DeferralPreferenceValidator(
                new ArrayList<>(List.of(
                        new DeferralPreferenceAllowedCounterpartyRule(new ArrayList<>(List.of("primary"))),
                        new DeferralPreferenceRequiredCounterpartyRule("deferral preference needs an entry"),
                        new DeferralPreferenceLabelLengthRule(86400),
                        new DeferralPreferenceCeilingRangeRule(6.4, 4861.1),
                        new DeferralPreferenceRequiredCodeRule("deferral preference needs a value"),
                        new DeferralPreferenceCodePrefixRule("Q"))));
    }
}

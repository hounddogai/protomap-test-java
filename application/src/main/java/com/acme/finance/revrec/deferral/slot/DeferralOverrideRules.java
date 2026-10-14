package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;

public final class DeferralOverrideRules {
    private DeferralOverrideRules() {}

    public static DeferralOverrideValidator defaultDeferralOverrideValidator() {
        return new DeferralOverrideValidator(
                new ArrayList<>(List.of(
                        new DeferralOverrideRequiredLabelRule("deferral override needs an entry"),
                        new DeferralOverrideCodeLengthRule(80),
                        new DeferralOverrideCodePrefixRule("X"),
                        new DeferralOverrideLabelLengthRule(32))));
    }
}

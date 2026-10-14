package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public final class PrimarySweepPolicyRules {
    private PrimarySweepPolicyRules() {}

    public static PrimarySweepPolicyValidator defaultPrimarySweepPolicyValidator() {
        return new PrimarySweepPolicyValidator(
                new ArrayList<>(List.of(
                        new PrimarySweepPolicyRequiredPhoneRule("primary sweep policy needs an entry"),
                        new PrimarySweepPolicyLabelLengthRule(1000),
                        new PrimarySweepPolicyRequiredLabelRule("primary sweep policy needs a value"),
                        new PrimarySweepPolicyTimezoneLengthRule(32),
                        new PrimarySweepPolicyCodePrefixRule("REF"),
                        new PrimarySweepPolicyPhoneLengthRule(32))));
    }
}

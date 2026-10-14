package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public final class LenientSweepPolicyRules {
    private LenientSweepPolicyRules() {}

    public static LenientSweepPolicyValidator defaultLenientSweepPolicyValidator() {
        return new LenientSweepPolicyValidator(
                new ArrayList<>(List.of(
                        new LenientSweepPolicyTitleLengthRule(64),
                        new LenientSweepPolicyCodePrefixRule("X"),
                        new LenientSweepPolicyPinnedGuardRule(4.3),
                        new LenientSweepPolicyRequiredCodeRule("lenient sweep policy needs a value"),
                        new LenientSweepPolicyRequiredTitleRule("lenient sweep policy needs this field"))));
    }
}

package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public final class SweepPolicyRules {
    private SweepPolicyRules() {}

    public static SweepPolicyValidator defaultSweepPolicyValidator() {
        return new SweepPolicyValidator(
                new ArrayList<>(List.of(
                        new SweepPolicyRequiredCodeRule("sweep policy needs an entry"),
                        new SweepPolicyValueDateRangeRule(80, 255),
                        new SweepPolicyDurationMinutesRangeRule(80, 80))));
    }
}

package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledSweepPolicyRules {
    private ScheduledSweepPolicyRules() {}

    public static ScheduledSweepPolicyValidator defaultScheduledSweepPolicyValidator() {
        return new ScheduledSweepPolicyValidator(
                new ArrayList<>(List.of(
                        new ScheduledSweepPolicyCodePrefixRule("OPS"),
                        new ScheduledSweepPolicyRequiredCodeRule("scheduled sweep policy needs a value"),
                        new ScheduledSweepPolicyAllowedCodeRule(new ArrayList<>(List.of("scheduled", "default"))),
                        new ScheduledSweepPolicyRequiredLabelRule("scheduled sweep policy needs an entry"))));
    }
}

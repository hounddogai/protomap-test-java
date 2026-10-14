package com.acme.finance.cashmgmt.sweep.profile;

import java.util.ArrayList;
import java.util.List;

public final class SweepProfileRules {
    private SweepProfileRules() {}

    public static SweepProfileValidator defaultSweepProfileValidator() {
        return new SweepProfileValidator(
                new ArrayList<>(List.of(
                        new SweepProfileAllowedCodeRule(new ArrayList<>(List.of("batched"))),
                        new SweepProfileRequiredDescriptionRule("sweep profile needs this field"),
                        new SweepProfileCodePrefixRule("ACM"),
                        new SweepProfileRequiredLabelRule("sweep profile needs a value"),
                        new SweepProfileDescriptionLengthRule(32),
                        new SweepProfileLabelLengthRule(255))));
    }
}

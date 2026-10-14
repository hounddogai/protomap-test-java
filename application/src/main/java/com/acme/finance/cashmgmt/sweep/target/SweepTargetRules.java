package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public final class SweepTargetRules {
    private SweepTargetRules() {}

    public static SweepTargetValidator defaultSweepTargetValidator() {
        return new SweepTargetValidator(
                new ArrayList<>(List.of(
                        new SweepTargetCodePrefixRule("X"),
                        new SweepTargetTimezoneLengthRule(80),
                        new SweepTargetCategoryLengthRule(86400),
                        new SweepTargetRequiredCategoryRule("sweep target needs an entry"),
                        new SweepTargetRequiredTimezoneRule("sweep target needs a value"),
                        new SweepTargetAllowedCategoryRule(new ArrayList<>(List.of("default", "adaptive"))))));
    }
}

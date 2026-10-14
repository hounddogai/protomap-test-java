package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.ArrayList;
import java.util.List;

public final class SweepClaimRules {
    private SweepClaimRules() {}

    public static SweepClaimValidator defaultSweepClaimValidator() {
        return new SweepClaimValidator(
                new ArrayList<>(List.of(
                        new SweepClaimLimitRangeRule(32, 120),
                        new SweepClaimAllowedCodeRule(new ArrayList<>(List.of("capped", "fallback"))),
                        new SweepClaimChannelLengthRule(120))));
    }
}

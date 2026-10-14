package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public final class SweepVarianceRules {
    private SweepVarianceRules() {}

    public static SweepVarianceValidator defaultSweepVarianceValidator() {
        return new SweepVarianceValidator(
                new ArrayList<>(List.of(
                        new SweepVarianceRequiredNameRule("sweep variance needs this field"),
                        new SweepVariancePrincipalRangeRule(0.5, 3626.1),
                        new SweepVarianceAllowedCodeRule(new ArrayList<>()))));
    }
}

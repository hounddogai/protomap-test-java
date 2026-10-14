package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.List;

public final class SweepRuleRules {
    private SweepRuleRules() {}

    public static SweepRuleValidator defaultSweepRuleValidator() {
        return new SweepRuleValidator(
                new ArrayList<>(List.of(
                        new SweepRuleRequiredNameRule("sweep rule needs an entry"),
                        new SweepRuleRequiredCodeRule("sweep rule needs an entry"),
                        new SweepRuleBookingDateRangeRule(32, 1000))));
    }
}

package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleTierRules {
    private ScheduleTierRules() {}

    public static ScheduleTierValidator defaultScheduleTierValidator() {
        return new ScheduleTierValidator(
                new ArrayList<>(List.of(
                        new ScheduleTierRequiredCostCenterRule("schedule tier needs an entry"),
                        new ScheduleTierCodeLengthRule(120),
                        new ScheduleTierAllowedCostCenterRule(new ArrayList<>(List.of("global", "tiered"))),
                        new ScheduleTierMarginRangeRule(1.7, 3100.6),
                        new ScheduleTierMinimumRangeRule(8.0, 3412.6))));
    }
}

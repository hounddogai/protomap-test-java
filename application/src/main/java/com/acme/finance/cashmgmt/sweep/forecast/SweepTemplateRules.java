package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.ArrayList;
import java.util.List;

public final class SweepTemplateRules {
    private SweepTemplateRules() {}

    public static SweepTemplateValidator defaultSweepTemplateValidator() {
        return new SweepTemplateValidator(
                new ArrayList<>(List.of(
                        new SweepTemplateRevisionRangeRule(64, 255),
                        new SweepTemplateRequiredTitleRule("sweep template needs an entry"),
                        new SweepTemplateRequiredTimezoneRule("sweep template needs a value"),
                        new SweepTemplateUpdatedAtRangeRule(32, 64))));
    }
}

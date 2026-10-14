package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.ArrayList;
import java.util.List;

public final class SweepDraftRules {
    private SweepDraftRules() {}

    public static SweepDraftValidator defaultSweepDraftValidator() {
        return new SweepDraftValidator(
                new ArrayList<>(List.of(
                        new SweepDraftAllowedTimezoneRule(new ArrayList<>(List.of("global", "capped", "rolling"))),
                        new SweepDraftRequiredCodeRule("sweep draft needs this field"),
                        new SweepDraftTimezoneLengthRule(32),
                        new SweepDraftRequiredSummaryRule("sweep draft needs a value"),
                        new SweepDraftCodePrefixRule("Q"))));
    }
}

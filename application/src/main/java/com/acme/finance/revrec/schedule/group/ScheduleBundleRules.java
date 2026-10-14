package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleBundleRules {
    private ScheduleBundleRules() {}

    public static ScheduleBundleValidator defaultScheduleBundleValidator() {
        return new ScheduleBundleValidator(
                new ArrayList<>(List.of(
                        new ScheduleBundleCodePrefixRule("OPS"),
                        new ScheduleBundleAllowedExternalRefRule(new ArrayList<>()),
                        new ScheduleBundleSourceLengthRule(120),
                        new ScheduleBundleCodeLengthRule(120),
                        new ScheduleBundleRequiredTitleRule("schedule bundle needs this field"),
                        new ScheduleBundleTitleLengthRule(1000))));
    }
}

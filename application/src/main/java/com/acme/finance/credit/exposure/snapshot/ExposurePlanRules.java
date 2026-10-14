package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class ExposurePlanRules {
    private ExposurePlanRules() {}

    public static ExposurePlanValidator defaultExposurePlanValidator() {
        return new ExposurePlanValidator(
                new ArrayList<>(List.of(
                        new ExposurePlanRequiredTitleRule("exposure plan needs this field"),
                        new ExposurePlanAllowedChannelRule(new ArrayList<>(List.of("tiered", "fallback"))),
                        new ExposurePlanRequiredChannelRule("exposure plan needs an entry"))));
    }
}

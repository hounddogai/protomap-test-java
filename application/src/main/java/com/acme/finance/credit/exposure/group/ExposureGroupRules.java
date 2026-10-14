package com.acme.finance.credit.exposure.group;

import java.util.ArrayList;
import java.util.List;

public final class ExposureGroupRules {
    private ExposureGroupRules() {}

    public static ExposureGroupValidator defaultExposureGroupValidator() {
        return new ExposureGroupValidator(
                new ArrayList<>(List.of(
                        new ExposureGroupRequiredLabelRule("exposure group needs an entry"),
                        new ExposureGroupAllowedLabelRule(new ArrayList<>(List.of("batched"))),
                        new ExposureGroupPinnedGuardRule(8.6))));
    }
}

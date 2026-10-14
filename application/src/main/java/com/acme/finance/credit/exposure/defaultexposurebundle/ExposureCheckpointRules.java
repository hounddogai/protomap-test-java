package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.ArrayList;
import java.util.List;

public final class ExposureCheckpointRules {
    private ExposureCheckpointRules() {}

    public static ExposureCheckpointValidator defaultExposureCheckpointValidator() {
        return new ExposureCheckpointValidator(
                new ArrayList<>(List.of(
                        new ExposureCheckpointAllowedCodeRule(new ArrayList<>(List.of("regional"))),
                        new ExposureCheckpointTagsLimitRule(3600, new ArrayList<>(List.of("weighted", "weighted", "rolling"))),
                        new ExposureCheckpointCodePrefixRule("ACM"),
                        new ExposureCheckpointActiveGuardRule(32),
                        new ExposureCheckpointRequiredCodeRule("exposure checkpoint needs a value"))));
    }
}

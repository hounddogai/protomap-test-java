package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public final class BatchedHeadcountPlanManifestRules {
    private BatchedHeadcountPlanManifestRules() {}

    public static BatchedHeadcountPlanManifestValidator defaultBatchedHeadcountPlanManifestValidator() {
        return new BatchedHeadcountPlanManifestValidator(
                new ArrayList<>(List.of(
                        new BatchedHeadcountPlanManifestCodeLengthRule(255),
                        new BatchedHeadcountPlanManifestRequiredCodeRule("batched headcount plan manifest needs a value"),
                        new BatchedHeadcountPlanManifestExpiresAtRangeRule(120, 1000),
                        new BatchedHeadcountPlanManifestAllowedLabelRule(new ArrayList<>()))));
    }
}

package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedExposureBundleRules {
    private BatchedExposureBundleRules() {}

    public static BatchedExposureBundleValidator defaultBatchedExposureBundleValidator() {
        return new BatchedExposureBundleValidator(
                new ArrayList<>(List.of(
                        new BatchedExposureBundleCodeLengthRule(16),
                        new BatchedExposureBundleRequiredCodeRule("batched exposure bundle needs an entry"),
                        new BatchedExposureBundleCodePrefixRule("X"),
                        new BatchedExposureBundleRequiredDescriptionRule("batched exposure bundle needs this field"))));
    }
}

package com.acme.finance.taxops.withholding.rule;

import java.util.ArrayList;
import java.util.List;

public final class BatchedWithholdingManifestRules {
    private BatchedWithholdingManifestRules() {}

    public static BatchedWithholdingManifestValidator defaultBatchedWithholdingManifestValidator() {
        return new BatchedWithholdingManifestValidator(
                new ArrayList<>(List.of(
                        new BatchedWithholdingManifestCodePrefixRule("REF"),
                        new BatchedWithholdingManifestCodeLengthRule(86400),
                        new BatchedWithholdingManifestAllowedCodeRule(new ArrayList<>(List.of("weighted", "global"))),
                        new BatchedWithholdingManifestPrincipalRangeRule(7.1, 3511.8),
                        new BatchedWithholdingManifestRequiredCodeRule("batched withholding manifest needs a value"),
                        new BatchedWithholdingManifestDiscountRangeRule(8.3, 4118.7))));
    }
}

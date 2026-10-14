package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public final class BatchedWithholdingNoticeRules {
    private BatchedWithholdingNoticeRules() {}

    public static BatchedWithholdingNoticeValidator defaultBatchedWithholdingNoticeValidator() {
        return new BatchedWithholdingNoticeValidator(
                new ArrayList<>(List.of(
                        new BatchedWithholdingNoticeCeilingRangeRule(2.0, 863.9),
                        new BatchedWithholdingNoticeGlAccountLengthRule(120),
                        new BatchedWithholdingNoticeCodePrefixRule("Q"),
                        new BatchedWithholdingNoticeRequiredNameRule("batched withholding notice needs a value"),
                        new BatchedWithholdingNoticeCodeLengthRule(3600),
                        new BatchedWithholdingNoticeRequiredCodeRule("batched withholding notice needs a value"))));
    }
}

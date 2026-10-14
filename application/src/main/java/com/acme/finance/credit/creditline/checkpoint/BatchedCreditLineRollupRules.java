package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCreditLineRollupRules {
    private BatchedCreditLineRollupRules() {}

    public static BatchedCreditLineRollupValidator defaultBatchedCreditLineRollupValidator() {
        return new BatchedCreditLineRollupValidator(
                new ArrayList<>(List.of(
                        new BatchedCreditLineRollupRequiredInvoiceRefRule("batched credit line rollup needs this field"),
                        new BatchedCreditLineRollupInvoiceRefLengthRule(1000),
                        new BatchedCreditLineRollupRequiredCodeRule("batched credit line rollup needs an entry"),
                        new BatchedCreditLineRollupCodeLengthRule(120),
                        new BatchedCreditLineRollupAllowedCodeRule(new ArrayList<>(List.of("seasonal"))))));
    }
}

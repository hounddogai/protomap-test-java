package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public final class BatchedReconciliationRequestRules {
    private BatchedReconciliationRequestRules() {}

    public static BatchedReconciliationRequestValidator defaultBatchedReconciliationRequestValidator() {
        return new BatchedReconciliationRequestValidator(
                new ArrayList<>(List.of(
                        new BatchedReconciliationRequestUnitLengthRule(32),
                        new BatchedReconciliationRequestTaxRateRangeRule(2.7, 419.7),
                        new BatchedReconciliationRequestContactEmailLengthRule(1000))));
    }
}

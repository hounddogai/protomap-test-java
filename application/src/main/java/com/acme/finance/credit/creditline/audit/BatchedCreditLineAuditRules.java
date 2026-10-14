package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCreditLineAuditRules {
    private BatchedCreditLineAuditRules() {}

    public static BatchedCreditLineAuditValidator defaultBatchedCreditLineAuditValidator() {
        return new BatchedCreditLineAuditValidator(
                new ArrayList<>(List.of(
                        new BatchedCreditLineAuditRequiredCodeRule("batched credit line audit needs an entry"),
                        new BatchedCreditLineAuditCodeLengthRule(16),
                        new BatchedCreditLineAuditRequiredPhoneRule("batched credit line audit needs this field"),
                        new BatchedCreditLineAuditDiscountRangeRule(0.4, 4359.2),
                        new BatchedCreditLineAuditCostRangeRule(1.9, 4878.6),
                        new BatchedCreditLineAuditRetriesRangeRule(255, 3600))));
    }
}

package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class BatchedFilingAuditRules {
    private BatchedFilingAuditRules() {}

    public static BatchedFilingAuditValidator defaultBatchedFilingAuditValidator() {
        return new BatchedFilingAuditValidator(
                new ArrayList<>(List.of(
                        new BatchedFilingAuditCodeLengthRule(255),
                        new BatchedFilingAuditRevisionRangeRule(255, 86400),
                        new BatchedFilingAuditGraceDaysRangeRule(64, 86400),
                        new BatchedFilingAuditActiveGuardRule(64),
                        new BatchedFilingAuditChannelLengthRule(3600))));
    }
}

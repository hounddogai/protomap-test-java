package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record BatchedCreditLineAuditRetriesRangeRule(int min, int max) implements BatchedCreditLineAuditRule {
    @Override
    public List<String> check(BatchedCreditLineAudit item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}

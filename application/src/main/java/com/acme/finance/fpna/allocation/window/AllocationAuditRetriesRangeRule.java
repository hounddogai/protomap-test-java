package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record AllocationAuditRetriesRangeRule(int min, int max) implements AllocationAuditRule {
    @Override
    public List<String> check(AllocationAudit item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}

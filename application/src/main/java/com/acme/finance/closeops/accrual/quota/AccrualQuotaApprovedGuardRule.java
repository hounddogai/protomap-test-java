package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record AccrualQuotaApprovedGuardRule(int limit) implements AccrualQuotaRule {
    @Override
    public List<String> check(AccrualQuota item) {
        if (item.isApproved() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while approved", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}

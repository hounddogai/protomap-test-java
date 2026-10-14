package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record BatchedFilingAuditActiveGuardRule(int limit) implements BatchedFilingAuditRule {
    @Override
    public List<String> check(BatchedFilingAudit item) {
        if (item.isActive() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while active", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}

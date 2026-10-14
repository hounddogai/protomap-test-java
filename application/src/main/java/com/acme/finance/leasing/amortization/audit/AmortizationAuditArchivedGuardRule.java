package com.acme.finance.leasing.amortization.audit;

import java.util.ArrayList;
import java.util.List;

public record AmortizationAuditArchivedGuardRule(double limit) implements AmortizationAuditRule {
    @Override
    public List<String> check(AmortizationAudit item) {
        if (item.isArchived() && item.getAmount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("amount %s exceeds %s while archived", item.getAmount(), limit)));
        }
        return new ArrayList<>();
    }
}

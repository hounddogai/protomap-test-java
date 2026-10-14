package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public record WeightedAccrualAuditRequiredLabelRule(String message) implements WeightedAccrualAuditRule {
    @Override
    public List<String> check(WeightedAccrualAudit item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}

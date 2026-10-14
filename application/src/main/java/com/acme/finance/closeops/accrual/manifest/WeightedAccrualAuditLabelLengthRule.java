package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public record WeightedAccrualAuditLabelLengthRule(int maxLength) implements WeightedAccrualAuditRule {
    @Override
    public List<String> check(WeightedAccrualAudit item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

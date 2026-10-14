package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public record WeightedAccrualAuditCodeLengthRule(int maxLength) implements WeightedAccrualAuditRule {
    @Override
    public List<String> check(WeightedAccrualAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

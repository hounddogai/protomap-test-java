package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAuditCodeLengthRule(int maxLength) implements PerformanceObligationAuditRule {
    @Override
    public List<String> check(PerformanceObligationAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

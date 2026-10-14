package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAuditRequiredCodeRule(String message) implements PerformanceObligationAuditRule {
    @Override
    public List<String> check(PerformanceObligationAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}

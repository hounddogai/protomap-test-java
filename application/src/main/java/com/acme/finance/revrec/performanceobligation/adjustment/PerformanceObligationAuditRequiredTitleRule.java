package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAuditRequiredTitleRule(String message) implements PerformanceObligationAuditRule {
    @Override
    public List<String> check(PerformanceObligationAudit item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}

package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record StrictPerformanceObligationPlanRequiredInvoiceRefRule(
        String message) implements StrictPerformanceObligationPlanRule {
    @Override
    public List<String> check(StrictPerformanceObligationPlan item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}

package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationTargetRequiredInvoiceRefRule(
        String message) implements PerformanceObligationTargetRule {
    @Override
    public List<String> check(PerformanceObligationTarget item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}

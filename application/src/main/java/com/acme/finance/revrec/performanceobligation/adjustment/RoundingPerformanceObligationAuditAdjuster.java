package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationAuditAdjuster(double step) implements PerformanceObligationAuditStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}

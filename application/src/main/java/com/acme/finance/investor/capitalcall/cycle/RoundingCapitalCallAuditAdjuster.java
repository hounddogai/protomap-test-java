package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallAuditAdjuster(double step) implements CapitalCallAuditAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}

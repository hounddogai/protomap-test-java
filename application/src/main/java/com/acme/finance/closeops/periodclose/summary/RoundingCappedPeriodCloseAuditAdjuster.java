package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedPeriodCloseAuditAdjuster(double step) implements CappedPeriodCloseAuditAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedPeriodCloseAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}

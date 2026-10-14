package com.acme.finance.credit.exposure.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureAuditAdjuster(double step) implements ExposureAuditStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}

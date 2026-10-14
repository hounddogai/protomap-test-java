package com.acme.finance.credit.exposure.audit;

public record MinimumExposureAuditAdjuster(double minimum) implements ExposureAuditStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposureAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

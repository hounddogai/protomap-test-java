package com.acme.finance.credit.exposure.audit;

public record PercentExposureAuditAdjuster(double percent) implements ExposureAuditStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

package com.acme.finance.leasing.amortization.reservation;

public record PercentTieredAmortizationAuditAdjuster(double percent) implements TieredAmortizationAuditStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredAmortizationAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

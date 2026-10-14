package com.acme.finance.closeops.accrual.quota;

public record PercentAccrualQuotaAdjuster(double percent) implements AccrualQuotaModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

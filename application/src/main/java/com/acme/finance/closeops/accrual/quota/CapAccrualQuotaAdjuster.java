package com.acme.finance.closeops.accrual.quota;

public record CapAccrualQuotaAdjuster(double cap) implements AccrualQuotaModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AccrualQuota item, double value) {
        return Math.min(value, cap);
    }
}

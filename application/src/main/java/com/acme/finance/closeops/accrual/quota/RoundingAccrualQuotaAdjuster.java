package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualQuotaAdjuster(double step) implements AccrualQuotaModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}

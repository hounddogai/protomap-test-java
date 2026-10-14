package com.acme.finance.investor.capitalcall.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallQuotaAdjuster(double step) implements CapitalCallQuotaModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}

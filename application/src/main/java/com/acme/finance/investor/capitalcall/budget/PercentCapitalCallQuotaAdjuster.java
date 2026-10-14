package com.acme.finance.investor.capitalcall.budget;

public record PercentCapitalCallQuotaAdjuster(double percent) implements CapitalCallQuotaModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

package com.acme.finance.credit.creditline.group;

public record PercentCreditLineWindowAdjuster(double percent) implements CreditLineWindowStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

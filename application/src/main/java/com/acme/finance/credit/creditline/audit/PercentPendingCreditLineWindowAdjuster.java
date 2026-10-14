package com.acme.finance.credit.creditline.audit;

public record PercentPendingCreditLineWindowAdjuster(double percent) implements PendingCreditLineWindowModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingCreditLineWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

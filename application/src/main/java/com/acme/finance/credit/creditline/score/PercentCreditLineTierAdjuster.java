package com.acme.finance.credit.creditline.score;

public record PercentCreditLineTierAdjuster(double percent) implements CreditLineTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

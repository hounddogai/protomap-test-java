package com.acme.finance.credit.creditline.checkpoint;

public record PercentCreditLineExceptionAdjuster(double percent) implements CreditLineExceptionFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

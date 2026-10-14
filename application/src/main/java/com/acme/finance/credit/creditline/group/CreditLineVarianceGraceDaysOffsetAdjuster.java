package com.acme.finance.credit.creditline.group;

public record CreditLineVarianceGraceDaysOffsetAdjuster(double weight) implements CreditLineVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(CreditLineVariance item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}

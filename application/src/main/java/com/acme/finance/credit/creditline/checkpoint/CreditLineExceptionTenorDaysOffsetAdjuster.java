package com.acme.finance.credit.creditline.checkpoint;

public record CreditLineExceptionTenorDaysOffsetAdjuster(double weight) implements CreditLineExceptionFactor {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(CreditLineException item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}

package com.acme.finance.taxops.taxlot.tier;

public record TaxLotGroupTenorDaysOffsetAdjuster(double weight) implements TaxLotGroupFactor {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(TaxLotGroup item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}

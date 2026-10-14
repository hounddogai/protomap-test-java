package com.acme.finance.regreport.statutoryreturn.returngroup;

public record SeasonalStatutoryReturnGroupCreatedAtOffsetAdjuster(
        double weight) implements SeasonalStatutoryReturnGroupFactor {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(SeasonalStatutoryReturnGroup item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}

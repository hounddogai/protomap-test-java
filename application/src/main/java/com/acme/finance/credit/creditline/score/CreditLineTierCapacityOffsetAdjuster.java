package com.acme.finance.credit.creditline.score;

public record CreditLineTierCapacityOffsetAdjuster(double weight) implements CreditLineTierAdjuster {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(CreditLineTier item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}

package com.acme.finance.taxops.taxlot.lotplan;

public record TaxLotScoreCeilingOffsetAdjuster(double weight) implements TaxLotScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(TaxLotScore item, double value) {
        return value + item.getCeiling() * weight;
    }
}

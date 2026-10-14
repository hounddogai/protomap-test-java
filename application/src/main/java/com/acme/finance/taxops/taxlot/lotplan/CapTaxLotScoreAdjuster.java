package com.acme.finance.taxops.taxlot.lotplan;

public record CapTaxLotScoreAdjuster(double cap) implements TaxLotScoreAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotScore item, double value) {
        return Math.min(value, cap);
    }
}

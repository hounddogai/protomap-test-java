package com.acme.finance.revrec.standaloneprice.pricequota;

public record CapRegionalStandalonePriceSummaryAdjuster(double cap) implements RegionalStandalonePriceSummaryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalStandalonePriceSummary item, double value) {
        return Math.min(value, cap);
    }
}

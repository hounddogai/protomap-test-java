package com.acme.finance.revrec.standaloneprice.pricequota;

public record MinimumRegionalStandalonePriceSummaryAdjuster(
        double minimum) implements RegionalStandalonePriceSummaryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalStandalonePriceSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

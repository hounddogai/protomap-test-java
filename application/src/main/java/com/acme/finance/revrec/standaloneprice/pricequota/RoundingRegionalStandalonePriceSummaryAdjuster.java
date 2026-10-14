package com.acme.finance.revrec.standaloneprice.pricequota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalStandalonePriceSummaryAdjuster(
        double step) implements RegionalStandalonePriceSummaryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalStandalonePriceSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}

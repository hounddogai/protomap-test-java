package com.acme.finance.revrec.standaloneprice.draft;

public record MinimumStandalonePriceDraftAdjuster(double minimum) implements StandalonePriceDraftAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

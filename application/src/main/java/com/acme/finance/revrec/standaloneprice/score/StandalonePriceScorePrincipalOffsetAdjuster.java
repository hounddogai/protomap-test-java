package com.acme.finance.revrec.standaloneprice.score;

public record StandalonePriceScorePrincipalOffsetAdjuster(double weight) implements StandalonePriceScoreFactor {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceScore item, double value) {
        return value + item.getPrincipal() * weight;
    }
}

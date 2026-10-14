package com.acme.finance.revrec.standaloneprice.score;

public record StandalonePricePolicyBookingDateOffsetAdjuster(double weight) implements StandalonePricePolicyModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(StandalonePricePolicy item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}

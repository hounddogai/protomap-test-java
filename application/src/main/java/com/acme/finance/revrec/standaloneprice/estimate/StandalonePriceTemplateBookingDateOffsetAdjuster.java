package com.acme.finance.revrec.standaloneprice.estimate;

public record StandalonePriceTemplateBookingDateOffsetAdjuster(
        double weight) implements StandalonePriceTemplateModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceTemplate item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}

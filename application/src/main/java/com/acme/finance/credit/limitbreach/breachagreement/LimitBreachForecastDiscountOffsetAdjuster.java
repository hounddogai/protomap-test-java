package com.acme.finance.credit.limitbreach.breachagreement;

public record LimitBreachForecastDiscountOffsetAdjuster(double weight) implements LimitBreachForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(LimitBreachForecast item, double value) {
        return value + item.getDiscount() * weight;
    }
}

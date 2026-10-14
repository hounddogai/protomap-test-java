package com.acme.finance.leasing.paymentschedule.baseline;

public record PaymentScheduleForecastAmountOffsetAdjuster(double weight) implements PaymentScheduleForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleForecast item, double value) {
        return value + item.getAmount() * weight;
    }
}

package com.acme.finance.leasing.paymentschedule.baseline;

public record CapPaymentScheduleForecastAdjuster(double cap) implements PaymentScheduleForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PaymentScheduleForecast item, double value) {
        return Math.min(value, cap);
    }
}

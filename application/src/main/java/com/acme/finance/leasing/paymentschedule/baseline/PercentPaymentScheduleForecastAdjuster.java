package com.acme.finance.leasing.paymentschedule.baseline;

public record PercentPaymentScheduleForecastAdjuster(double percent) implements PaymentScheduleForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PaymentScheduleForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

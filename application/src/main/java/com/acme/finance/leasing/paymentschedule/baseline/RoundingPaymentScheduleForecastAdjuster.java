package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleForecastAdjuster(double step) implements PaymentScheduleForecastAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}

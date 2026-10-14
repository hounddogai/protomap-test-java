package com.acme.finance.leasing.paymentschedule.baseline;

public final class PaymentScheduleForecasts {
    private PaymentScheduleForecasts() {}

    /** Starts a payment schedule forecast in status open. */
    public static PaymentScheduleForecast newPaymentScheduleForecast(String code, String name) {
        return new PaymentScheduleForecast(code, name, false, false, "", 0.0, "", PaymentScheduleForecastStatus.OPEN);
    }
}

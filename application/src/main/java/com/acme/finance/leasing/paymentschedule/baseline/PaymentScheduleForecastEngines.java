package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleForecastEngines {
    private PaymentScheduleForecastEngines() {}

    public static PaymentScheduleForecastEngine defaultPaymentScheduleForecastEngine(Registry flags) {
        return new PaymentScheduleForecastEngine(
                new ArrayList<>(List.of(
                        new FlaggedPaymentScheduleForecastAdjuster(flags, "payment-schedule-forecast-tiered", -9.6),
                        new PaymentScheduleForecastAmountOffsetAdjuster(0.54),
                        new RoundingPaymentScheduleForecastAdjuster(0.05),
                        new PercentPaymentScheduleForecastAdjuster(-17.5),
                        new TieredPaymentScheduleForecastAdjuster(
                                new ArrayList<>(List.of(1580.0, 2669.0)),
                                new ArrayList<>(List.of(1.03, 0.83))),
                        new CapPaymentScheduleForecastAdjuster(32301.0))),
                new ArrayList<>(),
                2.9,
                86984.1);
    }
}

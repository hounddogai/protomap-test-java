package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PaymentScheduleForecastWorkflows {
    private PaymentScheduleForecastWorkflows() {}

    public static PaymentScheduleForecastService newPaymentScheduleForecastService(PaymentScheduleForecastStore store, Clock clock, Registry flags) {
        return new PaymentScheduleForecastService(
                store,
                PaymentScheduleForecastRules.defaultPaymentScheduleForecastValidator(),
                clock,
                new ArrayList<>(),
                PaymentScheduleForecastEngines.defaultPaymentScheduleForecastEngine(flags));
    }
}

package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleBudgetEngines {
    private PaymentScheduleBudgetEngines() {}

    public static PaymentScheduleBudgetEngine defaultPaymentScheduleBudgetEngine(Registry flags) {
        return new PaymentScheduleBudgetEngine(
                new ArrayList<>(List.of(
                        new CapPaymentScheduleBudgetAdjuster(23180.0),
                        new PaymentScheduleBudgetInterestRateOffsetAdjuster(0.18),
                        new FlaggedPaymentScheduleBudgetAdjuster(flags, "payment-schedule-budget-seasonal", 7.9),
                        new MinimumPaymentScheduleBudgetAdjuster(4.1),
                        new RoundingPaymentScheduleBudgetAdjuster(0.05),
                        new SegmentPaymentScheduleBudgetAdjuster(
                                new HashMap<>(Map.of("west", 0.96, "north", 1.24, "retail", 1.06))))),
                new ArrayList<>(),
                3.6,
                93240.2);
    }
}

package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleBatchEngines {
    private PaymentScheduleBatchEngines() {}

    public static PaymentScheduleBatchEngine defaultPaymentScheduleBatchEngine(Registry flags) {
        return new PaymentScheduleBatchEngine(
                new ArrayList<>(List.of(
                        new CategoryPaymentScheduleBatchAdjuster(new HashMap<>(Map.of("online", 1.02, "retail", 1.12))),
                        new TieredPaymentScheduleBatchAdjuster(
                                new ArrayList<>(List.of(7749.0, 9878.0)),
                                new ArrayList<>(List.of(1.19, 1.14))),
                        new FlaggedPaymentScheduleBatchAdjuster(flags, "payment-schedule-batch-legacy", -1.2))),
                new ArrayList<>(),
                2.9,
                34344.1);
    }
}

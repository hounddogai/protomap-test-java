package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultPaymentScheduleBudgetEngines {
    private DefaultPaymentScheduleBudgetEngines() {}

    public static DefaultPaymentScheduleBudgetEngine defaultDefaultPaymentScheduleBudgetEngine(Registry flags) {
        return new DefaultPaymentScheduleBudgetEngine(
                new ArrayList<>(List.of(
                        new TieredDefaultPaymentScheduleBudgetAdjuster(
                                new ArrayList<>(List.of(2241.0, 8731.0)),
                                new ArrayList<>(List.of(1.01, 0.93))),
                        new UnitDefaultPaymentScheduleBudgetAdjuster(new HashMap<>(Map.of("east", 0.87))),
                        new MinimumDefaultPaymentScheduleBudgetAdjuster(32.4),
                        new PercentDefaultPaymentScheduleBudgetAdjuster(-13.1),
                        new FlaggedDefaultPaymentScheduleBudgetAdjuster(flags, "default-payment-schedule-budget-global", 4.8),
                        new DefaultPaymentScheduleBudgetCreatedAtOffsetAdjuster(1.65))),
                new ArrayList<>(),
                0.5,
                26636.1);
    }
}

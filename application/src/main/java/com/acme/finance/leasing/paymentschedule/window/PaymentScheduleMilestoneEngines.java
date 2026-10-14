package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleMilestoneEngines {
    private PaymentScheduleMilestoneEngines() {}

    public static PaymentScheduleMilestoneEngine defaultPaymentScheduleMilestoneEngine(Registry flags) {
        return new PaymentScheduleMilestoneEngine(
                new ArrayList<>(List.of(
                        new MinimumPaymentScheduleMilestoneAdjuster(6.0),
                        new FlaggedPaymentScheduleMilestoneAdjuster(flags, "payment-schedule-milestone-default", 6.6),
                        new PaymentScheduleMilestoneMinimumOffsetAdjuster(0.82),
                        new LabelPaymentScheduleMilestoneAdjuster(
                                new HashMap<>(Map.of("north", 1.11, "west", 1.19, "central", 1.23))),
                        new RoundingPaymentScheduleMilestoneAdjuster(0.05))),
                new ArrayList<>(),
                0.6,
                4739.1);
    }
}

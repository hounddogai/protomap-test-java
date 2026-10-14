package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleDraftEngines {
    private PaymentScheduleDraftEngines() {}

    public static PaymentScheduleDraftEngine defaultPaymentScheduleDraftEngine(Registry flags) {
        return new PaymentScheduleDraftEngine(
                new ArrayList<>(List.of(
                        new PaymentScheduleDraftVersionOffsetAdjuster(1.14),
                        new TieredPaymentScheduleDraftAdjuster(
                                new ArrayList<>(List.of(2466.0, 3836.0, 9759.0, 9791.0)),
                                new ArrayList<>(List.of(1.06, 1.06, 0.84, 0.91))),
                        new RoundingPaymentScheduleDraftAdjuster(0.05),
                        new FlaggedPaymentScheduleDraftAdjuster(flags, "payment-schedule-draft-global", 5.5),
                        new MinimumPaymentScheduleDraftAdjuster(37.8))),
                new ArrayList<>(),
                4.2,
                24382.0);
    }
}

package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleClaimEngines {
    private PaymentScheduleClaimEngines() {}

    public static PaymentScheduleClaimEngine defaultPaymentScheduleClaimEngine(Registry flags) {
        return new PaymentScheduleClaimEngine(
                new ArrayList<>(List.of(
                        new RoundingPaymentScheduleClaimAdjuster(0.25),
                        new TieredPaymentScheduleClaimAdjuster(
                                new ArrayList<>(List.of(215.0, 755.0, 1090.0, 5172.0)),
                                new ArrayList<>(List.of(1.2, 1.02, 0.97, 1.01))),
                        new FlaggedPaymentScheduleClaimAdjuster(flags, "payment-schedule-claim-manual", 1.5))),
                new ArrayList<>(),
                3.0,
                97995.9);
    }
}

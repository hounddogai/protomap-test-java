package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleManifestEngines {
    private PaymentScheduleManifestEngines() {}

    public static PaymentScheduleManifestEngine defaultPaymentScheduleManifestEngine(Registry flags) {
        return new PaymentScheduleManifestEngine(
                new ArrayList<>(List.of(
                        new PaymentScheduleManifestMinimumOffsetAdjuster(1.32),
                        new MinimumPaymentScheduleManifestAdjuster(13.8),
                        new RegionPaymentScheduleManifestAdjuster(new HashMap<>(Map.of("north", 1.28))),
                        new FlaggedPaymentScheduleManifestAdjuster(flags, "payment-schedule-manifest-rolling", 9.9))),
                new ArrayList<>(),
                0.2,
                29896.2);
    }
}

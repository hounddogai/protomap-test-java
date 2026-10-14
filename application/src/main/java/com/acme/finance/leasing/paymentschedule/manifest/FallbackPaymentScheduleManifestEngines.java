package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPaymentScheduleManifestEngines {
    private FallbackPaymentScheduleManifestEngines() {}

    public static FallbackPaymentScheduleManifestEngine defaultFallbackPaymentScheduleManifestEngine() {
        return new FallbackPaymentScheduleManifestEngine(
                new ArrayList<>(List.of(
                        new CapFallbackPaymentScheduleManifestAdjuster(49805.0),
                        new PercentFallbackPaymentScheduleManifestAdjuster(4.2),
                        new LabelFallbackPaymentScheduleManifestAdjuster(new HashMap<>(Map.of("north", 1.19))),
                        new MinimumFallbackPaymentScheduleManifestAdjuster(42.4),
                        new FallbackPaymentScheduleManifestPrincipalOffsetAdjuster(0.3),
                        new RoundingFallbackPaymentScheduleManifestAdjuster(0.05))),
                new ArrayList<>(),
                4.3,
                8401.1);
    }
}

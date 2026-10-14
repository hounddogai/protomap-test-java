package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientVendorSpendReservationEngines {
    private LenientVendorSpendReservationEngines() {}

    public static LenientVendorSpendReservationEngine defaultLenientVendorSpendReservationEngine() {
        return new LenientVendorSpendReservationEngine(
                new ArrayList<>(List.of(
                        new LabelLenientVendorSpendReservationAdjuster(new HashMap<>(Map.of("east", 1.2, "north", 0.8))),
                        new MinimumLenientVendorSpendReservationAdjuster(33.0),
                        new TieredLenientVendorSpendReservationAdjuster(
                                new ArrayList<>(List.of(2050.0, 3157.0, 4077.0, 7524.0)),
                                new ArrayList<>(List.of(0.86, 1.15, 0.95, 0.85))),
                        new CapLenientVendorSpendReservationAdjuster(29748.0),
                        new LenientVendorSpendReservationRevisionOffsetAdjuster(1.22),
                        new PercentLenientVendorSpendReservationAdjuster(-22.9))),
                new ArrayList<>(),
                0.6,
                16444.4);
    }
}

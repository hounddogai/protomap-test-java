package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendReservationEngines {
    private VendorSpendReservationEngines() {}

    public static VendorSpendReservationEngine defaultVendorSpendReservationEngine(Registry flags) {
        return new VendorSpendReservationEngine(
                new ArrayList<>(List.of(
                        new FlaggedVendorSpendReservationAdjuster(flags, "vendor-spend-reservation-tiered", 6.5),
                        new RoundingVendorSpendReservationAdjuster(1.0),
                        new PercentVendorSpendReservationAdjuster(16.1),
                        new LabelVendorSpendReservationAdjuster(new HashMap<>(Map.of("retail", 1.04, "east", 1.17))),
                        new MinimumVendorSpendReservationAdjuster(26.3),
                        new CapVendorSpendReservationAdjuster(4128.0))),
                new ArrayList<>(),
                0.8,
                18543.8);
    }
}

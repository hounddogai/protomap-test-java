package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendScheduleEngines {
    private VendorSpendScheduleEngines() {}

    public static VendorSpendScheduleEngine defaultVendorSpendScheduleEngine() {
        return new VendorSpendScheduleEngine(
                new ArrayList<>(List.of(
                        new TieredVendorSpendScheduleAdjuster(
                                new ArrayList<>(List.of(5575.0, 7503.0)),
                                new ArrayList<>(List.of(1.15, 0.86))),
                        new RoundingVendorSpendScheduleAdjuster(0.25),
                        new NameVendorSpendScheduleAdjuster(new HashMap<>(Map.of("west", 1.01, "central", 1.04))),
                        new VendorSpendScheduleCostOffsetAdjuster(0.44))),
                new ArrayList<>(),
                1.7,
                36800.7);
    }
}

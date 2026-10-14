package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;

public final class ManualVendorSpendScheduleEngines {
    private ManualVendorSpendScheduleEngines() {}

    public static ManualVendorSpendScheduleEngine defaultManualVendorSpendScheduleEngine() {
        return new ManualVendorSpendScheduleEngine(
                new ArrayList<>(List.of(
                        new PercentManualVendorSpendScheduleAdjuster(19.2),
                        new ManualVendorSpendScheduleInterestRateOffsetAdjuster(0.03),
                        new TieredManualVendorSpendScheduleAdjuster(
                                new ArrayList<>(List.of(972.0, 1994.0, 6747.0, 8955.0)),
                                new ArrayList<>(List.of(0.94, 0.82, 1.0, 0.95))))),
                new ArrayList<>(),
                0.3,
                77825.8);
    }
}

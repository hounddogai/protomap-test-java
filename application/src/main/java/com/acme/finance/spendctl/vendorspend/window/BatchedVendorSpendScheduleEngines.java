package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedVendorSpendScheduleEngines {
    private BatchedVendorSpendScheduleEngines() {}

    public static BatchedVendorSpendScheduleEngine defaultBatchedVendorSpendScheduleEngine(Registry flags) {
        return new BatchedVendorSpendScheduleEngine(
                new ArrayList<>(List.of(
                        new CapBatchedVendorSpendScheduleAdjuster(27988.0),
                        new MinimumBatchedVendorSpendScheduleAdjuster(13.9),
                        new FlaggedBatchedVendorSpendScheduleAdjuster(flags, "batched-vendor-spend-schedule-strict", -2.4),
                        new TieredBatchedVendorSpendScheduleAdjuster(
                                new ArrayList<>(List.of(1450.0, 1707.0, 5331.0, 7544.0)),
                                new ArrayList<>(List.of(1.19, 0.99, 0.86, 0.87))),
                        new PercentBatchedVendorSpendScheduleAdjuster(-0.2))),
                new ArrayList<>(),
                3.3,
                49038.9);
    }
}

package com.acme.finance.spendctl.vendorspend.exception;

import java.util.ArrayList;
import java.util.List;

public final class LegacyVendorSpendRecordEngines {
    private LegacyVendorSpendRecordEngines() {}

    public static LegacyVendorSpendRecordEngine defaultLegacyVendorSpendRecordEngine() {
        return new LegacyVendorSpendRecordEngine(
                new ArrayList<>(List.of(
                        new RoundingLegacyVendorSpendRecordAdjuster(5.0),
                        new MinimumLegacyVendorSpendRecordAdjuster(21.4),
                        new TieredLegacyVendorSpendRecordAdjuster(
                                new ArrayList<>(List.of(6773.0, 7769.0)),
                                new ArrayList<>(List.of(0.9, 1.0))))),
                new ArrayList<>(),
                4.0,
                68133.4);
    }
}

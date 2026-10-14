package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultVendorSpendGroupEngines {
    private DefaultVendorSpendGroupEngines() {}

    public static DefaultVendorSpendGroupEngine defaultDefaultVendorSpendGroupEngine() {
        return new DefaultVendorSpendGroupEngine(
                new ArrayList<>(List.of(
                        new DefaultVendorSpendGroupMarginOffsetAdjuster(1.51),
                        new SegmentDefaultVendorSpendGroupAdjuster(new HashMap<>(Map.of("central", 1.01))),
                        new PercentDefaultVendorSpendGroupAdjuster(-9.9))),
                new ArrayList<>(),
                0.2,
                15272.7);
    }
}

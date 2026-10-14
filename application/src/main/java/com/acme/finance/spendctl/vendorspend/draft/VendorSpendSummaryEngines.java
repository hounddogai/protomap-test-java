package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendSummaryEngines {
    private VendorSpendSummaryEngines() {}

    public static VendorSpendSummaryEngine defaultVendorSpendSummaryEngine(Registry flags) {
        return new VendorSpendSummaryEngine(
                new ArrayList<>(List.of(
                        new MinimumVendorSpendSummaryAdjuster(0.2),
                        new TieredVendorSpendSummaryAdjuster(
                                new ArrayList<>(List.of(2875.0, 5564.0, 5910.0, 9441.0)),
                                new ArrayList<>(List.of(1.02, 1.18, 0.95, 1.07))),
                        new FlaggedVendorSpendSummaryAdjuster(flags, "vendor-spend-summary-scheduled", 6.3),
                        new LocaleVendorSpendSummaryAdjuster(new HashMap<>(Map.of("east", 0.95, "north", 1.24))))),
                new ArrayList<>(),
                2.0,
                20285.4);
    }
}

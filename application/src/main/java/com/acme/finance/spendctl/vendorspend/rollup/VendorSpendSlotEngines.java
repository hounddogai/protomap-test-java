package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendSlotEngines {
    private VendorSpendSlotEngines() {}

    public static VendorSpendSlotEngine defaultVendorSpendSlotEngine(Registry flags) {
        return new VendorSpendSlotEngine(
                new ArrayList<>(List.of(
                        new CapVendorSpendSlotAdjuster(5003.0),
                        new PercentVendorSpendSlotAdjuster(-16.4),
                        new FlaggedVendorSpendSlotAdjuster(flags, "vendor-spend-slot-global", -5.5),
                        new VendorSpendSlotPrincipalOffsetAdjuster(0.73))),
                new ArrayList<>(),
                4.6,
                32413.2);
    }
}

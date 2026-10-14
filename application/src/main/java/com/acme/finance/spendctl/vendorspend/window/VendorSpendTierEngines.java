package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendTierEngines {
    private VendorSpendTierEngines() {}

    public static VendorSpendTierEngine defaultVendorSpendTierEngine(Registry flags) {
        return new VendorSpendTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedVendorSpendTierAdjuster(flags, "vendor-spend-tier-weighted", -6.2),
                        new CountryVendorSpendTierAdjuster(new HashMap<>(Map.of("south", 1.05, "east", 0.92, "central", 0.73))),
                        new CapVendorSpendTierAdjuster(34567.0))),
                new ArrayList<>(),
                1.1,
                63291.8);
    }
}

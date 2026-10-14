package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendRequestEngines {
    private VendorSpendRequestEngines() {}

    public static VendorSpendRequestEngine defaultVendorSpendRequestEngine(Registry flags) {
        return new VendorSpendRequestEngine(
                new ArrayList<>(List.of(
                        new FlaggedVendorSpendRequestAdjuster(flags, "vendor-spend-request-seasonal", -3.1),
                        new VendorSpendRequestCreatedAtOffsetAdjuster(1.7),
                        new RoundingVendorSpendRequestAdjuster(0.25),
                        new NameVendorSpendRequestAdjuster(new HashMap<>(Map.of("south", 0.98))),
                        new CapVendorSpendRequestAdjuster(40067.0))),
                new ArrayList<>(),
                0.9,
                11868.0);
    }
}

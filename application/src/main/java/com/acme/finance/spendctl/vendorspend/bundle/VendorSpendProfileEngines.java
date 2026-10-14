package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendProfileEngines {
    private VendorSpendProfileEngines() {}

    public static VendorSpendProfileEngine defaultVendorSpendProfileEngine(Registry flags) {
        return new VendorSpendProfileEngine(
                new ArrayList<>(List.of(
                        new RoundingVendorSpendProfileAdjuster(5.0),
                        new VendorSpendProfileExposureOffsetAdjuster(1.68),
                        new PercentVendorSpendProfileAdjuster(-22.6),
                        new FlaggedVendorSpendProfileAdjuster(flags, "vendor-spend-profile-batched", 2.2),
                        new TieredVendorSpendProfileAdjuster(
                                new ArrayList<>(List.of(1897.0, 2068.0, 8423.0, 9221.0)),
                                new ArrayList<>(List.of(1.01, 0.97, 0.96, 0.9))),
                        new CapVendorSpendProfileAdjuster(20256.0))),
                new ArrayList<>(),
                0.4,
                64021.2);
    }
}

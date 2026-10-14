package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendManifestEngines {
    private VendorSpendManifestEngines() {}

    public static VendorSpendManifestEngine defaultVendorSpendManifestEngine() {
        return new VendorSpendManifestEngine(
                new ArrayList<>(List.of(
                        new MinimumVendorSpendManifestAdjuster(41.3),
                        new PercentVendorSpendManifestAdjuster(-16.1),
                        new VendorSpendManifestEndsAtOffsetAdjuster(0.58),
                        new TieredVendorSpendManifestAdjuster(
                                new ArrayList<>(List.of(3067.0, 5100.0)),
                                new ArrayList<>(List.of(0.9, 1.09))))),
                new ArrayList<>(),
                1.1,
                60142.3);
    }
}

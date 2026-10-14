package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryReceiptManifestEngines {
    private PrimaryReceiptManifestEngines() {}

    public static PrimaryReceiptManifestEngine defaultPrimaryReceiptManifestEngine(Registry flags) {
        return new PrimaryReceiptManifestEngine(
                new ArrayList<>(List.of(
                        new FlaggedPrimaryReceiptManifestAdjuster(flags, "primary-receipt-manifest-strict", -3.3),
                        new PercentPrimaryReceiptManifestAdjuster(-21.9),
                        new CapPrimaryReceiptManifestAdjuster(31219.0),
                        new TieredPrimaryReceiptManifestAdjuster(
                                new ArrayList<>(List.of(278.0, 4157.0, 7891.0, 8735.0)),
                                new ArrayList<>(List.of(0.92, 0.88, 1.05, 0.84))))),
                new ArrayList<>(),
                4.0,
                54641.0);
    }
}

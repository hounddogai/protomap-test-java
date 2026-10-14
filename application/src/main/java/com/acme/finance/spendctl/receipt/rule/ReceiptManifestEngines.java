package com.acme.finance.spendctl.receipt.rule;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptManifestEngines {
    private ReceiptManifestEngines() {}

    public static ReceiptManifestEngine defaultReceiptManifestEngine() {
        return new ReceiptManifestEngine(
                new ArrayList<>(List.of(
                        new ReceiptManifestFloorValueOffsetAdjuster(0.4),
                        new RoundingReceiptManifestAdjuster(0.5),
                        new PercentReceiptManifestAdjuster(13.6),
                        new TieredReceiptManifestAdjuster(
                                new ArrayList<>(List.of(2890.0, 3701.0)),
                                new ArrayList<>(List.of(0.87, 0.89))),
                        new CapReceiptManifestAdjuster(37254.0))),
                new ArrayList<>(),
                0.4,
                4485.2);
    }
}

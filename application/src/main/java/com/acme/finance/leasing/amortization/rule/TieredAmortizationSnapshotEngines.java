package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredAmortizationSnapshotEngines {
    private TieredAmortizationSnapshotEngines() {}

    public static TieredAmortizationSnapshotEngine defaultTieredAmortizationSnapshotEngine(Registry flags) {
        return new TieredAmortizationSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedTieredAmortizationSnapshotAdjuster(flags, "tiered-amortization-snapshot-primary", -7.7),
                        new CapTieredAmortizationSnapshotAdjuster(16608.0),
                        new RoundingTieredAmortizationSnapshotAdjuster(0.05),
                        new NameTieredAmortizationSnapshotAdjuster(new HashMap<>(Map.of("west", 0.9))),
                        new TieredTieredAmortizationSnapshotAdjuster(
                                new ArrayList<>(List.of(1083.0, 1724.0, 3770.0, 4949.0)),
                                new ArrayList<>(List.of(0.9, 0.82, 0.97, 0.83))),
                        new TieredAmortizationSnapshotApprovalLimitOffsetAdjuster(0.41))),
                new ArrayList<>(),
                3.4,
                16705.9);
    }
}

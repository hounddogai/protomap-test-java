package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotSnapshotEngines {
    private TaxLotSnapshotEngines() {}

    public static TaxLotSnapshotEngine defaultTaxLotSnapshotEngine(Registry flags) {
        return new TaxLotSnapshotEngine(
                new ArrayList<>(List.of(
                        new PercentTaxLotSnapshotAdjuster(-11.8),
                        new MinimumTaxLotSnapshotAdjuster(7.1),
                        new FlaggedTaxLotSnapshotAdjuster(flags, "tax-lot-snapshot-global", -6.6),
                        new TaxLotSnapshotRatioOffsetAdjuster(0.64),
                        new ChannelTaxLotSnapshotAdjuster(new HashMap<>(Map.of("south", 0.89, "retail", 0.75))))),
                new ArrayList<>(),
                2.0,
                20846.2);
    }
}

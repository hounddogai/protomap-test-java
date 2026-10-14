package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalWithholdingSnapshotEngines {
    private SeasonalWithholdingSnapshotEngines() {}

    public static SeasonalWithholdingSnapshotEngine defaultSeasonalWithholdingSnapshotEngine(Registry flags) {
        return new SeasonalWithholdingSnapshotEngine(
                new ArrayList<>(List.of(
                        new SeasonalWithholdingSnapshotVersionOffsetAdjuster(1.19),
                        new FlaggedSeasonalWithholdingSnapshotAdjuster(flags, "seasonal-withholding-snapshot-manual", -3.8),
                        new TitleSeasonalWithholdingSnapshotAdjuster(new HashMap<>(Map.of("online", 1.23))),
                        new MinimumSeasonalWithholdingSnapshotAdjuster(6.7))),
                new ArrayList<>(),
                0.6,
                26742.6);
    }
}

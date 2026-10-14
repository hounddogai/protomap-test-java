package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingSnapshotEngines {
    private FilingSnapshotEngines() {}

    public static FilingSnapshotEngine defaultFilingSnapshotEngine(Registry flags) {
        return new FilingSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedFilingSnapshotAdjuster(flags, "filing-snapshot-batched", 0.5),
                        new PercentFilingSnapshotAdjuster(14.4),
                        new RoundingFilingSnapshotAdjuster(0.25),
                        new LabelFilingSnapshotAdjuster(new HashMap<>(Map.of("south", 1.36))),
                        new MinimumFilingSnapshotAdjuster(16.6))),
                new ArrayList<>(),
                0.5,
                37717.9);
    }
}

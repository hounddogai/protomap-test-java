package com.acme.finance.taxops.filing.filingentry;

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
                        new FlaggedFilingSnapshotAdjuster(flags, "filing-snapshot-seasonal", -0.3),
                        new RoundingFilingSnapshotAdjuster(1.0),
                        new LabelFilingSnapshotAdjuster(new HashMap<>(Map.of("online", 1.09, "retail", 1.2, "east", 1.22))),
                        new CapFilingSnapshotAdjuster(24533.0))),
                new ArrayList<>(),
                3.3,
                47402.5);
    }
}

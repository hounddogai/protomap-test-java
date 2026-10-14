package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalConsolidationDraftEngines {
    private GlobalConsolidationDraftEngines() {}

    public static GlobalConsolidationDraftEngine defaultGlobalConsolidationDraftEngine(Registry flags) {
        return new GlobalConsolidationDraftEngine(
                new ArrayList<>(List.of(
                        new FlaggedGlobalConsolidationDraftAdjuster(flags, "global-consolidation-draft-lenient", -6.1),
                        new SegmentGlobalConsolidationDraftAdjuster(
                                new HashMap<>(Map.of("east", 0.91, "retail", 0.88, "west", 1.26))),
                        new PercentGlobalConsolidationDraftAdjuster(-22.8),
                        new GlobalConsolidationDraftThresholdOffsetAdjuster(1.12))),
                new ArrayList<>(),
                4.1,
                2151.0);
    }
}

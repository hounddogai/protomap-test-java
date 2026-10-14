package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ConsolidationDigestEngines {
    private ConsolidationDigestEngines() {}

    public static ConsolidationDigestEngine defaultConsolidationDigestEngine(Registry flags) {
        return new ConsolidationDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedConsolidationDigestAdjuster(flags, "consolidation-digest-strict", -6.3),
                        new ConsolidationDigestEndsAtOffsetAdjuster(1.4),
                        new TieredConsolidationDigestAdjuster(
                                new ArrayList<>(List.of(1791.0, 5343.0, 8661.0)),
                                new ArrayList<>(List.of(0.92, 1.07, 0.86))))),
                new ArrayList<>(),
                0.9,
                22897.0);
    }
}

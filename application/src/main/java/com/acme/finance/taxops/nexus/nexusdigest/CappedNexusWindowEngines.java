package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedNexusWindowEngines {
    private CappedNexusWindowEngines() {}

    public static CappedNexusWindowEngine defaultCappedNexusWindowEngine(Registry flags) {
        return new CappedNexusWindowEngine(
                new ArrayList<>(List.of(
                        new MinimumCappedNexusWindowAdjuster(46.1),
                        new RegionCappedNexusWindowAdjuster(new HashMap<>(Map.of("central", 0.71, "retail", 0.81))),
                        new FlaggedCappedNexusWindowAdjuster(flags, "capped-nexus-window-scheduled", 0.1))),
                new ArrayList<>(),
                1.1,
                42210.3);
    }
}

package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredFilingTierEngines {
    private TieredFilingTierEngines() {}

    public static TieredFilingTierEngine defaultTieredFilingTierEngine(Registry flags) {
        return new TieredFilingTierEngine(
                new ArrayList<>(List.of(
                        new TitleTieredFilingTierAdjuster(new HashMap<>(Map.of("retail", 1.27, "central", 1.09, "east", 1.39))),
                        new FlaggedTieredFilingTierAdjuster(flags, "tiered-filing-tier-weighted", 9.7),
                        new TieredFilingTierPrincipalOffsetAdjuster(0.28))),
                new ArrayList<>(),
                3.3,
                50625.4);
    }
}

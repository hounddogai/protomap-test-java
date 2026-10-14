package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalWithholdingDigestEngines {
    private GlobalWithholdingDigestEngines() {}

    public static GlobalWithholdingDigestEngine defaultGlobalWithholdingDigestEngine(Registry flags) {
        return new GlobalWithholdingDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedGlobalWithholdingDigestAdjuster(flags, "global-withholding-digest-legacy", 2.0),
                        new CapGlobalWithholdingDigestAdjuster(41425.0),
                        new TitleGlobalWithholdingDigestAdjuster(new HashMap<>(Map.of("south", 0.75))),
                        new RoundingGlobalWithholdingDigestAdjuster(0.25),
                        new MinimumGlobalWithholdingDigestAdjuster(18.6),
                        new PercentGlobalWithholdingDigestAdjuster(-9.8))),
                new ArrayList<>(),
                3.9,
                20469.4);
    }
}

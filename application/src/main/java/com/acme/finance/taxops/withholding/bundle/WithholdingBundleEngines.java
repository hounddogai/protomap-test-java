package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingBundleEngines {
    private WithholdingBundleEngines() {}

    public static WithholdingBundleEngine defaultWithholdingBundleEngine() {
        return new WithholdingBundleEngine(
                new ArrayList<>(List.of(
                        new MinimumWithholdingBundleAdjuster(13.2),
                        new CapWithholdingBundleAdjuster(6941.0),
                        new RoundingWithholdingBundleAdjuster(0.1),
                        new TieredWithholdingBundleAdjuster(
                                new ArrayList<>(List.of(5698.0, 7417.0)),
                                new ArrayList<>(List.of(0.82, 0.83))),
                        new NameWithholdingBundleAdjuster(new HashMap<>(Map.of("east", 1.38, "online", 0.88, "south", 1.26))),
                        new WithholdingBundleCeilingOffsetAdjuster(1.54))),
                new ArrayList<>(),
                0.9,
                21893.8);
    }
}

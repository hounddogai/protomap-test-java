package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WithholdingRollupEngines {
    private WithholdingRollupEngines() {}

    public static WithholdingRollupEngine defaultWithholdingRollupEngine(Registry flags) {
        return new WithholdingRollupEngine(
                new ArrayList<>(List.of(
                        new CapWithholdingRollupAdjuster(43215.0),
                        new RoundingWithholdingRollupAdjuster(1.0),
                        new WithholdingRollupPrincipalOffsetAdjuster(0.58),
                        new TieredWithholdingRollupAdjuster(
                                new ArrayList<>(List.of(1501.0, 4459.0, 9122.0, 9433.0)),
                                new ArrayList<>(List.of(0.82, 1.08, 1.03, 1.15))),
                        new FlaggedWithholdingRollupAdjuster(flags, "withholding-rollup-rolling", 2.2))),
                new ArrayList<>(),
                2.4,
                52619.2);
    }
}

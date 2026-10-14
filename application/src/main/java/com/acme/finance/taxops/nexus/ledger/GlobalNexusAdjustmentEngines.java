package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalNexusAdjustmentEngines {
    private GlobalNexusAdjustmentEngines() {}

    public static GlobalNexusAdjustmentEngine defaultGlobalNexusAdjustmentEngine(Registry flags) {
        return new GlobalNexusAdjustmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedGlobalNexusAdjustmentAdjuster(flags, "global-nexus-adjustment-fallback", 6.1),
                        new CapGlobalNexusAdjustmentAdjuster(47481.0),
                        new MinimumGlobalNexusAdjustmentAdjuster(4.8))),
                new ArrayList<>(),
                1.6,
                24987.2);
    }
}

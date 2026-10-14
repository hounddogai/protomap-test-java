package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualCovenantTierEngines {
    private ManualCovenantTierEngines() {}

    public static ManualCovenantTierEngine defaultManualCovenantTierEngine(Registry flags) {
        return new ManualCovenantTierEngine(
                new ArrayList<>(List.of(
                        new CapManualCovenantTierAdjuster(4982.0),
                        new PercentManualCovenantTierAdjuster(13.4),
                        new TieredManualCovenantTierAdjuster(
                                new ArrayList<>(List.of(1311.0, 7243.0, 9101.0)),
                                new ArrayList<>(List.of(1.05, 0.87, 1.19))),
                        new ManualCovenantTierTaxRateOffsetAdjuster(1.52),
                        new RoundingManualCovenantTierAdjuster(5.0),
                        new FlaggedManualCovenantTierAdjuster(flags, "manual-covenant-tier-regional", -0.5))),
                new ArrayList<>(),
                3.1,
                30457.7);
    }
}

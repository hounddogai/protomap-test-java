package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalStatutoryReturnTargetEngines {
    private RegionalStatutoryReturnTargetEngines() {}

    public static RegionalStatutoryReturnTargetEngine defaultRegionalStatutoryReturnTargetEngine(Registry flags) {
        return new RegionalStatutoryReturnTargetEngine(
                new ArrayList<>(List.of(
                        new FlaggedRegionalStatutoryReturnTargetAdjuster(
                                flags,
                                "regional-statutory-return-target-regional",
                                -0.3),
                        new RegionalStatutoryReturnTargetCeilingOffsetAdjuster(1.96),
                        new TieredRegionalStatutoryReturnTargetAdjuster(
                                new ArrayList<>(List.of(2956.0, 9729.0)),
                                new ArrayList<>(List.of(0.99, 1.11))),
                        new MinimumRegionalStatutoryReturnTargetAdjuster(26.4))),
                new ArrayList<>(),
                4.5,
                91331.4);
    }
}

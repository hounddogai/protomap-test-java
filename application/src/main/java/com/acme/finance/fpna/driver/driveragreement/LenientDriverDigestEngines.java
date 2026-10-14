package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientDriverDigestEngines {
    private LenientDriverDigestEngines() {}

    public static LenientDriverDigestEngine defaultLenientDriverDigestEngine(Registry flags) {
        return new LenientDriverDigestEngine(
                new ArrayList<>(List.of(
                        new TieredLenientDriverDigestAdjuster(
                                new ArrayList<>(List.of(244.0, 3103.0, 3981.0, 9327.0)),
                                new ArrayList<>(List.of(1.14, 1.16, 0.89, 0.91))),
                        new PercentLenientDriverDigestAdjuster(14.6),
                        new RoundingLenientDriverDigestAdjuster(1.0),
                        new FlaggedLenientDriverDigestAdjuster(flags, "lenient-driver-digest-seasonal", -3.5),
                        new RegionLenientDriverDigestAdjuster(
                                new HashMap<>(Map.of("west", 1.25, "central", 1.37, "online", 0.87))))),
                new ArrayList<>(),
                0.4,
                12021.0);
    }
}

package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryDriverOverrideEngines {
    private PrimaryDriverOverrideEngines() {}

    public static PrimaryDriverOverrideEngine defaultPrimaryDriverOverrideEngine(Registry flags) {
        return new PrimaryDriverOverrideEngine(
                new ArrayList<>(List.of(
                        new CapPrimaryDriverOverrideAdjuster(25951.0),
                        new FlaggedPrimaryDriverOverrideAdjuster(flags, "primary-driver-override-adaptive", 4.3),
                        new TieredPrimaryDriverOverrideAdjuster(
                                new ArrayList<>(List.of(2818.0, 3797.0, 5782.0, 5991.0)),
                                new ArrayList<>(List.of(0.92, 1.16, 1.16, 1.07))))),
                new ArrayList<>(),
                1.9,
                9157.2);
    }
}

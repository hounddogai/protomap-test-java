package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.List;

public final class NexusBundleEngines {
    private NexusBundleEngines() {}

    public static NexusBundleEngine defaultNexusBundleEngine() {
        return new NexusBundleEngine(
                new ArrayList<>(List.of(
                        new CapNexusBundleAdjuster(15956.0),
                        new NexusBundleBookingDateOffsetAdjuster(0.92),
                        new MinimumNexusBundleAdjuster(1.5))),
                new ArrayList<>(),
                4.0,
                63622.5);
    }
}

package com.acme.finance.taxops.nexus.entry;

import java.util.ArrayList;
import java.util.List;

public final class RollingNexusEntryEngines {
    private RollingNexusEntryEngines() {}

    public static RollingNexusEntryEngine defaultRollingNexusEntryEngine() {
        return new RollingNexusEntryEngine(
                new ArrayList<>(List.of(
                        new RollingNexusEntryBookingDateOffsetAdjuster(1.44),
                        new MinimumRollingNexusEntryAdjuster(46.3),
                        new PercentRollingNexusEntryAdjuster(-1.4))),
                new ArrayList<>(),
                1.8,
                64683.5);
    }
}

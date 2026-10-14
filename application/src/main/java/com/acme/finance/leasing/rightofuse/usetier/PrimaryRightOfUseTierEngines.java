package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryRightOfUseTierEngines {
    private PrimaryRightOfUseTierEngines() {}

    public static PrimaryRightOfUseTierEngine defaultPrimaryRightOfUseTierEngine() {
        return new PrimaryRightOfUseTierEngine(
                new ArrayList<>(List.of(
                        new LocalePrimaryRightOfUseTierAdjuster(
                                new HashMap<>(Map.of("central", 1.06, "online", 1.01, "south", 1.19))),
                        new PercentPrimaryRightOfUseTierAdjuster(-22.5),
                        new RoundingPrimaryRightOfUseTierAdjuster(5.0),
                        new CapPrimaryRightOfUseTierAdjuster(40055.0),
                        new MinimumPrimaryRightOfUseTierAdjuster(17.3))),
                new ArrayList<>(),
                2.0,
                90694.6);
    }
}

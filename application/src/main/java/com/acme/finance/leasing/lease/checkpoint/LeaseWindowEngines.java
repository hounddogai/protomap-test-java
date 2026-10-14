package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseWindowEngines {
    private LeaseWindowEngines() {}

    public static LeaseWindowEngine defaultLeaseWindowEngine(Registry flags) {
        return new LeaseWindowEngine(
                new ArrayList<>(List.of(
                        new RoundingLeaseWindowAdjuster(0.05),
                        new NameLeaseWindowAdjuster(new HashMap<>(Map.of("south", 1.04))),
                        new MinimumLeaseWindowAdjuster(13.1),
                        new FlaggedLeaseWindowAdjuster(flags, "lease-window-regional", 8.5))),
                new ArrayList<>(),
                1.0,
                75575.2);
    }
}

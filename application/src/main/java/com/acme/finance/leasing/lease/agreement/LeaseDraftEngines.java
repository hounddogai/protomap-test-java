package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseDraftEngines {
    private LeaseDraftEngines() {}

    public static LeaseDraftEngine defaultLeaseDraftEngine(Registry flags) {
        return new LeaseDraftEngine(
                new ArrayList<>(List.of(
                        new TitleLeaseDraftAdjuster(new HashMap<>(Map.of("north", 0.76, "east", 0.88))),
                        new FlaggedLeaseDraftAdjuster(flags, "lease-draft-scheduled", -5.5),
                        new TieredLeaseDraftAdjuster(
                                new ArrayList<>(List.of(7806.0, 7954.0, 8853.0)),
                                new ArrayList<>(List.of(1.08, 0.98, 0.81))))),
                new ArrayList<>(),
                2.2,
                6269.7);
    }
}

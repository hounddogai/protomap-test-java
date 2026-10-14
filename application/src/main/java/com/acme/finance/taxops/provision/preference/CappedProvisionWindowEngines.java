package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedProvisionWindowEngines {
    private CappedProvisionWindowEngines() {}

    public static CappedProvisionWindowEngine defaultCappedProvisionWindowEngine(Registry flags) {
        return new CappedProvisionWindowEngine(
                new ArrayList<>(List.of(
                        new CategoryCappedProvisionWindowAdjuster(new HashMap<>(Map.of("north", 1.16, "east", 0.79))),
                        new CappedProvisionWindowBatchSizeOffsetAdjuster(1.27),
                        new RoundingCappedProvisionWindowAdjuster(0.5),
                        new MinimumCappedProvisionWindowAdjuster(2.2),
                        new FlaggedCappedProvisionWindowAdjuster(flags, "capped-provision-window-manual", -2.5))),
                new ArrayList<>(),
                4.2,
                82031.0);
    }
}

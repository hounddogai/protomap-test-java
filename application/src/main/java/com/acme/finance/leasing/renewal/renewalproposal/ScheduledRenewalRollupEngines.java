package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledRenewalRollupEngines {
    private ScheduledRenewalRollupEngines() {}

    public static ScheduledRenewalRollupEngine defaultScheduledRenewalRollupEngine(Registry flags) {
        return new ScheduledRenewalRollupEngine(
                new ArrayList<>(List.of(
                        new SourceScheduledRenewalRollupAdjuster(
                                new HashMap<>(Map.of("north", 1.29, "east", 1.35, "south", 1.07))),
                        new CapScheduledRenewalRollupAdjuster(38297.0),
                        new FlaggedScheduledRenewalRollupAdjuster(flags, "scheduled-renewal-rollup-seasonal", 8.3))),
                new ArrayList<>(),
                4.8,
                76958.5);
    }
}

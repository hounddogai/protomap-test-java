package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyPlanVersionRollupEngines {
    private LegacyPlanVersionRollupEngines() {}

    public static LegacyPlanVersionRollupEngine defaultLegacyPlanVersionRollupEngine(Registry flags) {
        return new LegacyPlanVersionRollupEngine(
                new ArrayList<>(List.of(
                        new PercentLegacyPlanVersionRollupAdjuster(-8.9),
                        new MinimumLegacyPlanVersionRollupAdjuster(27.2),
                        new ChannelLegacyPlanVersionRollupAdjuster(
                                new HashMap<>(Map.of("central", 1.06, "north", 0.78, "online", 1.23))),
                        new CapLegacyPlanVersionRollupAdjuster(28982.0),
                        new FlaggedLegacyPlanVersionRollupAdjuster(flags, "legacy-plan-version-rollup-scheduled", -4.7))),
                new ArrayList<>(),
                1.5,
                92436.8);
    }
}

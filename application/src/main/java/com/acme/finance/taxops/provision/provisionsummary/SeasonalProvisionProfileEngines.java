package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalProvisionProfileEngines {
    private SeasonalProvisionProfileEngines() {}

    public static SeasonalProvisionProfileEngine defaultSeasonalProvisionProfileEngine(Registry flags) {
        return new SeasonalProvisionProfileEngine(
                new ArrayList<>(List.of(
                        new LabelSeasonalProvisionProfileAdjuster(new HashMap<>(Map.of("south", 1.15, "online", 1.01))),
                        new CapSeasonalProvisionProfileAdjuster(36773.0),
                        new TieredSeasonalProvisionProfileAdjuster(
                                new ArrayList<>(List.of(421.0, 3349.0)),
                                new ArrayList<>(List.of(1.02, 0.88))),
                        new FlaggedSeasonalProvisionProfileAdjuster(flags, "seasonal-provision-profile-rolling", -0.9),
                        new PercentSeasonalProvisionProfileAdjuster(-5.1),
                        new SeasonalProvisionProfileGraceDaysOffsetAdjuster(1.4))),
                new ArrayList<>(),
                2.9,
                50121.7);
    }
}

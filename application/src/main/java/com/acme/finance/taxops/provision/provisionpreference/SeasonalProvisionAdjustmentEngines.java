package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalProvisionAdjustmentEngines {
    private SeasonalProvisionAdjustmentEngines() {}

    public static SeasonalProvisionAdjustmentEngine defaultSeasonalProvisionAdjustmentEngine(Registry flags) {
        return new SeasonalProvisionAdjustmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalProvisionAdjustmentAdjuster(flags, "seasonal-provision-adjustment-regional", 5.7),
                        new SeasonalProvisionAdjustmentRateOffsetAdjuster(1.8),
                        new CapSeasonalProvisionAdjustmentAdjuster(1361.0))),
                new ArrayList<>(),
                3.3,
                96027.2);
    }
}

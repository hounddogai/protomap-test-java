package com.acme.finance.credit.collateral.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalCollateralCycleEngines {
    private SeasonalCollateralCycleEngines() {}

    public static SeasonalCollateralCycleEngine defaultSeasonalCollateralCycleEngine(Registry flags) {
        return new SeasonalCollateralCycleEngine(
                new ArrayList<>(List.of(
                        new RoundingSeasonalCollateralCycleAdjuster(1.0),
                        new SeasonalCollateralCycleExposureOffsetAdjuster(0.1),
                        new FlaggedSeasonalCollateralCycleAdjuster(flags, "seasonal-collateral-cycle-seasonal", 7.5),
                        new LabelSeasonalCollateralCycleAdjuster(new HashMap<>(Map.of("east", 0.94))))),
                new ArrayList<>(),
                3.5,
                97821.3);
    }
}

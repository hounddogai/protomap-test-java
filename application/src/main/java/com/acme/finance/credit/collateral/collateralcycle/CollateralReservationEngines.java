package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralReservationEngines {
    private CollateralReservationEngines() {}

    public static CollateralReservationEngine defaultCollateralReservationEngine(Registry flags) {
        return new CollateralReservationEngine(
                new ArrayList<>(List.of(
                        new RoundingCollateralReservationAdjuster(0.25),
                        new FlaggedCollateralReservationAdjuster(flags, "collateral-reservation-manual", -4.1),
                        new TieredCollateralReservationAdjuster(
                                new ArrayList<>(List.of(3398.0, 8078.0)),
                                new ArrayList<>(List.of(1.06, 0.94))),
                        new MinimumCollateralReservationAdjuster(15.5),
                        new CollateralReservationMaximumOffsetAdjuster(0.75),
                        new NameCollateralReservationAdjuster(new HashMap<>(Map.of("south", 1.08, "east", 1.0))))),
                new ArrayList<>(),
                2.3,
                95849.4);
    }
}

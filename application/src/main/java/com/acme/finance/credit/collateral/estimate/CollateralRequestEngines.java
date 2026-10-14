package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralRequestEngines {
    private CollateralRequestEngines() {}

    public static CollateralRequestEngine defaultCollateralRequestEngine(Registry flags) {
        return new CollateralRequestEngine(
                new ArrayList<>(List.of(
                        new RoundingCollateralRequestAdjuster(0.25),
                        new FlaggedCollateralRequestAdjuster(flags, "collateral-request-rolling", -6.2),
                        new NameCollateralRequestAdjuster(new HashMap<>(Map.of("south", 1.07, "east", 0.74))))),
                new ArrayList<>(),
                1.4,
                38319.9);
    }
}

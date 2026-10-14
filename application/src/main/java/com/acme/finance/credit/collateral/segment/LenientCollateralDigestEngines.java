package com.acme.finance.credit.collateral.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientCollateralDigestEngines {
    private LenientCollateralDigestEngines() {}

    public static LenientCollateralDigestEngine defaultLenientCollateralDigestEngine() {
        return new LenientCollateralDigestEngine(
                new ArrayList<>(List.of(
                        new LenientCollateralDigestValueDateOffsetAdjuster(1.71),
                        new LabelLenientCollateralDigestAdjuster(new HashMap<>(Map.of("south", 1.13))),
                        new RoundingLenientCollateralDigestAdjuster(0.1),
                        new CapLenientCollateralDigestAdjuster(19053.0),
                        new TieredLenientCollateralDigestAdjuster(
                                new ArrayList<>(List.of(868.0, 4081.0, 9283.0)),
                                new ArrayList<>(List.of(1.13, 1.15, 0.84))))),
                new ArrayList<>(),
                4.8,
                27969.8);
    }
}

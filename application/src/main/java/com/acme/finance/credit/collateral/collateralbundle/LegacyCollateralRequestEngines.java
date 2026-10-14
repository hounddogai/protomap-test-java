package com.acme.finance.credit.collateral.collateralbundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyCollateralRequestEngines {
    private LegacyCollateralRequestEngines() {}

    public static LegacyCollateralRequestEngine defaultLegacyCollateralRequestEngine() {
        return new LegacyCollateralRequestEngine(
                new ArrayList<>(List.of(
                        new SourceLegacyCollateralRequestAdjuster(new HashMap<>(Map.of("south", 0.72, "east", 0.74))),
                        new CapLegacyCollateralRequestAdjuster(44556.0),
                        new LegacyCollateralRequestVersionOffsetAdjuster(0.77),
                        new MinimumLegacyCollateralRequestAdjuster(5.2))),
                new ArrayList<>(),
                0.4,
                91367.4);
    }
}

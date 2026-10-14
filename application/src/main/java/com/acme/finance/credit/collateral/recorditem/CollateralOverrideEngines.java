package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralOverrideEngines {
    private CollateralOverrideEngines() {}

    public static CollateralOverrideEngine defaultCollateralOverrideEngine(Registry flags) {
        return new CollateralOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumCollateralOverrideAdjuster(47.7),
                        new FlaggedCollateralOverrideAdjuster(flags, "collateral-override-global", 4.2),
                        new CapCollateralOverrideAdjuster(48167.0),
                        new CollateralOverrideTaxRateOffsetAdjuster(1.01),
                        new LabelCollateralOverrideAdjuster(new HashMap<>(Map.of("retail", 0.78))),
                        new PercentCollateralOverrideAdjuster(8.4))),
                new ArrayList<>(),
                2.2,
                7688.5);
    }
}

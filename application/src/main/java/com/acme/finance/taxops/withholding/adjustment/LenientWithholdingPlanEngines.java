package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientWithholdingPlanEngines {
    private LenientWithholdingPlanEngines() {}

    public static LenientWithholdingPlanEngine defaultLenientWithholdingPlanEngine(Registry flags) {
        return new LenientWithholdingPlanEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientWithholdingPlanAdjuster(39.2),
                        new RoundingLenientWithholdingPlanAdjuster(0.5),
                        new FlaggedLenientWithholdingPlanAdjuster(flags, "lenient-withholding-plan-seasonal", 5.0),
                        new PercentLenientWithholdingPlanAdjuster(5.6),
                        new TieredLenientWithholdingPlanAdjuster(
                                new ArrayList<>(List.of(1171.0, 8968.0, 9221.0)),
                                new ArrayList<>(List.of(1.0, 0.88, 1.06))))),
                new ArrayList<>(),
                1.3,
                50032.0);
    }
}

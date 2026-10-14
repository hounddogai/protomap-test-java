package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnPlanEngines {
    private TaxReturnPlanEngines() {}

    public static TaxReturnPlanEngine defaultTaxReturnPlanEngine() {
        return new TaxReturnPlanEngine(
                new ArrayList<>(List.of(
                        new RoundingTaxReturnPlanAdjuster(5.0),
                        new TaxReturnPlanTenorDaysOffsetAdjuster(1.16),
                        new TitleTaxReturnPlanAdjuster(new HashMap<>(Map.of("retail", 0.81, "east", 0.82))),
                        new TieredTaxReturnPlanAdjuster(
                                new ArrayList<>(List.of(4161.0, 5051.0, 5687.0, 7261.0)),
                                new ArrayList<>(List.of(0.93, 1.03, 1.16, 1.14))),
                        new PercentTaxReturnPlanAdjuster(-22.8))),
                new ArrayList<>(),
                3.5,
                61305.5);
    }
}

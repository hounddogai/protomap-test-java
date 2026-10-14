package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotPlanEngines {
    private TaxLotPlanEngines() {}

    public static TaxLotPlanEngine defaultTaxLotPlanEngine() {
        return new TaxLotPlanEngine(
                new ArrayList<>(List.of(
                        new RoundingTaxLotPlanAdjuster(0.25),
                        new CapTaxLotPlanAdjuster(4634.0),
                        new MinimumTaxLotPlanAdjuster(6.1),
                        new TaxLotPlanCreatedAtOffsetAdjuster(1.02))),
                new ArrayList<>(),
                4.4,
                88743.2);
    }
}

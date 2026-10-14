package com.acme.finance.taxops.taxlot.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotVarianceEngines {
    private TaxLotVarianceEngines() {}

    public static TaxLotVarianceEngine defaultTaxLotVarianceEngine(Registry flags) {
        return new TaxLotVarianceEngine(
                new ArrayList<>(List.of(
                        new FlaggedTaxLotVarianceAdjuster(flags, "tax-lot-variance-capped", -2.0),
                        new RoundingTaxLotVarianceAdjuster(0.25),
                        new PercentTaxLotVarianceAdjuster(2.2),
                        new TieredTaxLotVarianceAdjuster(
                                new ArrayList<>(List.of(4963.0, 8268.0, 9044.0)),
                                new ArrayList<>(List.of(1.04, 0.93, 0.88))))),
                new ArrayList<>(),
                1.5,
                6142.4);
    }
}

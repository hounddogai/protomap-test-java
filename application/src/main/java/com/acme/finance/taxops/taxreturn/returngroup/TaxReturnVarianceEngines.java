package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxReturnVarianceEngines {
    private TaxReturnVarianceEngines() {}

    public static TaxReturnVarianceEngine defaultTaxReturnVarianceEngine(Registry flags) {
        return new TaxReturnVarianceEngine(
                new ArrayList<>(List.of(
                        new CapTaxReturnVarianceAdjuster(40976.0),
                        new FlaggedTaxReturnVarianceAdjuster(flags, "tax-return-variance-capped", -9.1),
                        new TieredTaxReturnVarianceAdjuster(
                                new ArrayList<>(List.of(2947.0, 5595.0, 9038.0, 9715.0)),
                                new ArrayList<>(List.of(0.85, 0.9, 0.83, 0.81))),
                        new TaxReturnVarianceRevisionOffsetAdjuster(0.33),
                        new RoundingTaxReturnVarianceAdjuster(5.0))),
                new ArrayList<>(),
                1.7,
                44324.7);
    }
}

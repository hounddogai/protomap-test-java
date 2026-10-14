package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalTaxReturnAdjustmentEngines {
    private RegionalTaxReturnAdjustmentEngines() {}

    public static RegionalTaxReturnAdjustmentEngine defaultRegionalTaxReturnAdjustmentEngine(Registry flags) {
        return new RegionalTaxReturnAdjustmentEngine(
                new ArrayList<>(List.of(
                        new RoundingRegionalTaxReturnAdjustmentAdjuster(1.0),
                        new TieredRegionalTaxReturnAdjustmentAdjuster(
                                new ArrayList<>(List.of(1440.0, 3875.0)),
                                new ArrayList<>(List.of(0.94, 1.0))),
                        new MinimumRegionalTaxReturnAdjustmentAdjuster(26.0),
                        new FlaggedRegionalTaxReturnAdjustmentAdjuster(flags, "regional-tax-return-adjustment-seasonal", 1.2))),
                new ArrayList<>(),
                3.3,
                33970.6);
    }
}

package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotRollupEngines {
    private TaxLotRollupEngines() {}

    public static TaxLotRollupEngine defaultTaxLotRollupEngine(Registry flags) {
        return new TaxLotRollupEngine(
                new ArrayList<>(List.of(
                        new TieredTaxLotRollupAdjuster(
                                new ArrayList<>(List.of(883.0, 3125.0)),
                                new ArrayList<>(List.of(1.17, 0.87))),
                        new RoundingTaxLotRollupAdjuster(0.05),
                        new FlaggedTaxLotRollupAdjuster(flags, "tax-lot-rollup-primary", 7.5))),
                new ArrayList<>(),
                1.1,
                37004.9);
    }
}

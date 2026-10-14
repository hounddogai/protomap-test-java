package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultTaxLotGroupEngines {
    private DefaultTaxLotGroupEngines() {}

    public static DefaultTaxLotGroupEngine defaultDefaultTaxLotGroupEngine(Registry flags) {
        return new DefaultTaxLotGroupEngine(
                new ArrayList<>(List.of(
                        new CapDefaultTaxLotGroupAdjuster(38139.0),
                        new FlaggedDefaultTaxLotGroupAdjuster(flags, "default-tax-lot-group-batched", 6.0),
                        new PercentDefaultTaxLotGroupAdjuster(16.5),
                        new TieredDefaultTaxLotGroupAdjuster(
                                new ArrayList<>(List.of(4378.0, 4605.0, 5897.0, 8862.0)),
                                new ArrayList<>(List.of(0.92, 0.86, 1.14, 0.81))),
                        new RoundingDefaultTaxLotGroupAdjuster(0.1),
                        new MinimumDefaultTaxLotGroupAdjuster(24.9))),
                new ArrayList<>(),
                2.8,
                49402.0);
    }
}

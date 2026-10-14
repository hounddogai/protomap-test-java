package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxReturnCycleEngines {
    private TaxReturnCycleEngines() {}

    public static TaxReturnCycleEngine defaultTaxReturnCycleEngine(Registry flags) {
        return new TaxReturnCycleEngine(
                new ArrayList<>(List.of(
                        new FlaggedTaxReturnCycleAdjuster(flags, "tax-return-cycle-primary", 8.6),
                        new CapTaxReturnCycleAdjuster(48691.0),
                        new PercentTaxReturnCycleAdjuster(-11.7),
                        new RoundingTaxReturnCycleAdjuster(0.05),
                        new TieredTaxReturnCycleAdjuster(
                                new ArrayList<>(List.of(3635.0, 5762.0, 6655.0, 9002.0)),
                                new ArrayList<>(List.of(0.93, 1.02, 0.93, 1.11))))),
                new ArrayList<>(),
                4.4,
                50454.9);
    }
}

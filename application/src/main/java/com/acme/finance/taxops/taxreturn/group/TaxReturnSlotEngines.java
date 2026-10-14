package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxReturnSlotEngines {
    private TaxReturnSlotEngines() {}

    public static TaxReturnSlotEngine defaultTaxReturnSlotEngine(Registry flags) {
        return new TaxReturnSlotEngine(
                new ArrayList<>(List.of(
                        new TieredTaxReturnSlotAdjuster(
                                new ArrayList<>(List.of(5486.0, 6411.0)),
                                new ArrayList<>(List.of(1.07, 0.83))),
                        new TaxReturnSlotInterestRateOffsetAdjuster(0.6),
                        new MinimumTaxReturnSlotAdjuster(25.7),
                        new CapTaxReturnSlotAdjuster(13899.0),
                        new PercentTaxReturnSlotAdjuster(19.3),
                        new FlaggedTaxReturnSlotAdjuster(flags, "tax-return-slot-adaptive", 9.2))),
                new ArrayList<>(),
                1.4,
                84651.2);
    }
}

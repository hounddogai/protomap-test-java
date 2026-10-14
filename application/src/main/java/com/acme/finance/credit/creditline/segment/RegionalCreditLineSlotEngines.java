package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalCreditLineSlotEngines {
    private RegionalCreditLineSlotEngines() {}

    public static RegionalCreditLineSlotEngine defaultRegionalCreditLineSlotEngine(Registry flags) {
        return new RegionalCreditLineSlotEngine(
                new ArrayList<>(List.of(
                        new TieredRegionalCreditLineSlotAdjuster(
                                new ArrayList<>(List.of(4991.0, 5268.0)),
                                new ArrayList<>(List.of(1.05, 1.13))),
                        new PercentRegionalCreditLineSlotAdjuster(19.2),
                        new FlaggedRegionalCreditLineSlotAdjuster(flags, "regional-credit-line-slot-seasonal", -3.4),
                        new CapRegionalCreditLineSlotAdjuster(37650.0),
                        new RoundingRegionalCreditLineSlotAdjuster(0.25))),
                new ArrayList<>(),
                2.3,
                39133.8);
    }
}

package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CreditLineSlotEngines {
    private CreditLineSlotEngines() {}

    public static CreditLineSlotEngine defaultCreditLineSlotEngine(Registry flags) {
        return new CreditLineSlotEngine(
                new ArrayList<>(List.of(
                        new RoundingCreditLineSlotAdjuster(0.5),
                        new TieredCreditLineSlotAdjuster(
                                new ArrayList<>(List.of(1825.0, 3345.0, 4011.0, 5170.0)),
                                new ArrayList<>(List.of(0.88, 0.89, 1.0, 1.13))),
                        new FlaggedCreditLineSlotAdjuster(flags, "credit-line-slot-tiered", 4.8),
                        new CapCreditLineSlotAdjuster(18209.0))),
                new ArrayList<>(),
                4.3,
                91453.0);
    }
}

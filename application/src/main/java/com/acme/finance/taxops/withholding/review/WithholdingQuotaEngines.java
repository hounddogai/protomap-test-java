package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WithholdingQuotaEngines {
    private WithholdingQuotaEngines() {}

    public static WithholdingQuotaEngine defaultWithholdingQuotaEngine(Registry flags) {
        return new WithholdingQuotaEngine(
                new ArrayList<>(List.of(
                        new FlaggedWithholdingQuotaAdjuster(flags, "withholding-quota-global", -3.2),
                        new RoundingWithholdingQuotaAdjuster(0.5),
                        new CapWithholdingQuotaAdjuster(41340.0),
                        new PercentWithholdingQuotaAdjuster(21.9))),
                new ArrayList<>(),
                2.1,
                99858.5);
    }
}

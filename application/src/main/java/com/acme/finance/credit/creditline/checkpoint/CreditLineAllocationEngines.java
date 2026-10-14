package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineAllocationEngines {
    private CreditLineAllocationEngines() {}

    public static CreditLineAllocationEngine defaultCreditLineAllocationEngine(Registry flags) {
        return new CreditLineAllocationEngine(
                new ArrayList<>(List.of(
                        new PercentCreditLineAllocationAdjuster(-10.9),
                        new LocaleCreditLineAllocationAdjuster(new HashMap<>(Map.of("central", 0.71))),
                        new CreditLineAllocationPrincipalOffsetAdjuster(0.53),
                        new FlaggedCreditLineAllocationAdjuster(flags, "credit-line-allocation-tiered", 1.3),
                        new TieredCreditLineAllocationAdjuster(
                                new ArrayList<>(List.of(1286.0, 7260.0, 8940.0)),
                                new ArrayList<>(List.of(0.83, 1.05, 0.97))),
                        new RoundingCreditLineAllocationAdjuster(0.1))),
                new ArrayList<>(),
                2.4,
                54499.0);
    }
}

package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineProfileEngines {
    private CreditLineProfileEngines() {}

    public static CreditLineProfileEngine defaultCreditLineProfileEngine() {
        return new CreditLineProfileEngine(
                new ArrayList<>(List.of(
                        new LabelCreditLineProfileAdjuster(
                                new HashMap<>(Map.of("north", 1.35, "online", 1.07, "central", 0.79))),
                        new TieredCreditLineProfileAdjuster(
                                new ArrayList<>(List.of(4042.0, 4338.0, 4929.0, 7339.0)),
                                new ArrayList<>(List.of(1.16, 1.16, 1.11, 1.19))),
                        new CreditLineProfileRetriesOffsetAdjuster(2.0),
                        new CapCreditLineProfileAdjuster(9945.0),
                        new MinimumCreditLineProfileAdjuster(22.5))),
                new ArrayList<>(),
                1.2,
                45617.0);
    }
}

package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineExceptionEngines {
    private CreditLineExceptionEngines() {}

    public static CreditLineExceptionEngine defaultCreditLineExceptionEngine() {
        return new CreditLineExceptionEngine(
                new ArrayList<>(List.of(
                        new CreditLineExceptionTenorDaysOffsetAdjuster(0.41),
                        new TitleCreditLineExceptionAdjuster(new HashMap<>(Map.of("west", 1.4, "north", 0.7))),
                        new CapCreditLineExceptionAdjuster(43282.0),
                        new PercentCreditLineExceptionAdjuster(-14.4),
                        new RoundingCreditLineExceptionAdjuster(0.5),
                        new TieredCreditLineExceptionAdjuster(
                                new ArrayList<>(List.of(5307.0, 8078.0, 8178.0)),
                                new ArrayList<>(List.of(0.84, 0.85, 1.01))))),
                new ArrayList<>(),
                4.1,
                89914.4);
    }
}

package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineVarianceEngines {
    private CreditLineVarianceEngines() {}

    public static CreditLineVarianceEngine defaultCreditLineVarianceEngine() {
        return new CreditLineVarianceEngine(
                new ArrayList<>(List.of(
                        new MinimumCreditLineVarianceAdjuster(41.8),
                        new PercentCreditLineVarianceAdjuster(23.7),
                        new CreditLineVarianceGraceDaysOffsetAdjuster(1.61),
                        new CapCreditLineVarianceAdjuster(43332.0),
                        new UnitCreditLineVarianceAdjuster(new HashMap<>(Map.of("south", 1.32))))),
                new ArrayList<>(),
                4.6,
                20615.9);
    }
}

package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineQuotaEngines {
    private CreditLineQuotaEngines() {}

    public static CreditLineQuotaEngine defaultCreditLineQuotaEngine() {
        return new CreditLineQuotaEngine(
                new ArrayList<>(List.of(
                        new TitleCreditLineQuotaAdjuster(new HashMap<>(Map.of("east", 0.99, "west", 1.32))),
                        new MinimumCreditLineQuotaAdjuster(39.7),
                        new TieredCreditLineQuotaAdjuster(
                                new ArrayList<>(List.of(225.0, 5826.0, 8747.0)),
                                new ArrayList<>(List.of(1.12, 1.17, 0.88))))),
                new ArrayList<>(),
                1.8,
                20880.3);
    }
}

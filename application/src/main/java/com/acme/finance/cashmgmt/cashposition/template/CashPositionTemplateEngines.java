package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionTemplateEngines {
    private CashPositionTemplateEngines() {}

    public static CashPositionTemplateEngine defaultCashPositionTemplateEngine() {
        return new CashPositionTemplateEngine(
                new ArrayList<>(List.of(
                        new TieredCashPositionTemplateAdjuster(
                                new ArrayList<>(List.of(3059.0, 7397.0)),
                                new ArrayList<>(List.of(0.91, 0.99))),
                        new MinimumCashPositionTemplateAdjuster(45.9),
                        new RoundingCashPositionTemplateAdjuster(0.5),
                        new PercentCashPositionTemplateAdjuster(-8.1),
                        new TitleCashPositionTemplateAdjuster(
                                new HashMap<>(Map.of("retail", 1.2, "east", 1.02, "central", 0.84))))),
                new ArrayList<>(),
                3.0,
                11857.2);
    }
}

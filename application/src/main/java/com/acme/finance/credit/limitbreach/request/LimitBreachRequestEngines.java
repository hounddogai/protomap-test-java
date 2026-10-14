package com.acme.finance.credit.limitbreach.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachRequestEngines {
    private LimitBreachRequestEngines() {}

    public static LimitBreachRequestEngine defaultLimitBreachRequestEngine() {
        return new LimitBreachRequestEngine(
                new ArrayList<>(List.of(
                        new TieredLimitBreachRequestAdjuster(
                                new ArrayList<>(List.of(2123.0, 3128.0, 5821.0, 6439.0)),
                                new ArrayList<>(List.of(0.96, 0.98, 1.1, 1.01))),
                        new LabelLimitBreachRequestAdjuster(new HashMap<>(Map.of("north", 1.31, "central", 1.12))),
                        new RoundingLimitBreachRequestAdjuster(1.0))),
                new ArrayList<>(),
                4.3,
                32772.2);
    }
}

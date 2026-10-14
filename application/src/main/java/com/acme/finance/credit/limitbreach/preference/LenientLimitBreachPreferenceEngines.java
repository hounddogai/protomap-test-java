package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientLimitBreachPreferenceEngines {
    private LenientLimitBreachPreferenceEngines() {}

    public static LenientLimitBreachPreferenceEngine defaultLenientLimitBreachPreferenceEngine() {
        return new LenientLimitBreachPreferenceEngine(
                new ArrayList<>(List.of(
                        new TieredLenientLimitBreachPreferenceAdjuster(
                                new ArrayList<>(List.of(902.0, 5403.0, 9996.0)),
                                new ArrayList<>(List.of(0.81, 0.97, 1.11))),
                        new LenientLimitBreachPreferenceQuantityOffsetAdjuster(1.18),
                        new PercentLenientLimitBreachPreferenceAdjuster(2.0),
                        new RoundingLenientLimitBreachPreferenceAdjuster(0.25),
                        new LabelLenientLimitBreachPreferenceAdjuster(new HashMap<>(Map.of("south", 0.87))),
                        new CapLenientLimitBreachPreferenceAdjuster(49199.0))),
                new ArrayList<>(),
                1.3,
                13813.9);
    }
}

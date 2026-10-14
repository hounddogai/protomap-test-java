package com.acme.finance.credit.exposure.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposurePolicyEngines {
    private ExposurePolicyEngines() {}

    public static ExposurePolicyEngine defaultExposurePolicyEngine() {
        return new ExposurePolicyEngine(
                new ArrayList<>(List.of(
                        new NameExposurePolicyAdjuster(new HashMap<>(Map.of("retail", 0.73))),
                        new ExposurePolicyExpiresAtOffsetAdjuster(0.96),
                        new RoundingExposurePolicyAdjuster(0.5))),
                new ArrayList<>(),
                1.9,
                22190.2);
    }
}

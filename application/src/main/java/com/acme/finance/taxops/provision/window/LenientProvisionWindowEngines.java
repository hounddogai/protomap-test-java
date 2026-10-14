package com.acme.finance.taxops.provision.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientProvisionWindowEngines {
    private LenientProvisionWindowEngines() {}

    public static LenientProvisionWindowEngine defaultLenientProvisionWindowEngine() {
        return new LenientProvisionWindowEngine(
                new ArrayList<>(List.of(
                        new TieredLenientProvisionWindowAdjuster(
                                new ArrayList<>(List.of(305.0, 3349.0, 9749.0)),
                                new ArrayList<>(List.of(0.81, 0.99, 1.18))),
                        new CapLenientProvisionWindowAdjuster(30501.0),
                        new MinimumLenientProvisionWindowAdjuster(34.7),
                        new UnitLenientProvisionWindowAdjuster(new HashMap<>(Map.of("online", 0.81))),
                        new PercentLenientProvisionWindowAdjuster(8.3))),
                new ArrayList<>(),
                3.5,
                37484.9);
    }
}

package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProvisionExceptionEngines {
    private ProvisionExceptionEngines() {}

    public static ProvisionExceptionEngine defaultProvisionExceptionEngine() {
        return new ProvisionExceptionEngine(
                new ArrayList<>(List.of(
                        new ProvisionExceptionCostOffsetAdjuster(0.89),
                        new TieredProvisionExceptionAdjuster(
                                new ArrayList<>(List.of(3088.0, 3747.0, 8591.0)),
                                new ArrayList<>(List.of(0.92, 1.17, 1.12))),
                        new RoundingProvisionExceptionAdjuster(0.5),
                        new LabelProvisionExceptionAdjuster(new HashMap<>(Map.of("west", 0.93))),
                        new PercentProvisionExceptionAdjuster(-23.9))),
                new ArrayList<>(),
                0.9,
                38963.1);
    }
}

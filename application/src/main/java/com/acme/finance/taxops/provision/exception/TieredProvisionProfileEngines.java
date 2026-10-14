package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.List;

public final class TieredProvisionProfileEngines {
    private TieredProvisionProfileEngines() {}

    public static TieredProvisionProfileEngine defaultTieredProvisionProfileEngine() {
        return new TieredProvisionProfileEngine(
                new ArrayList<>(List.of(
                        new TieredTieredProvisionProfileAdjuster(
                                new ArrayList<>(List.of(1730.0, 4851.0)),
                                new ArrayList<>(List.of(0.85, 1.19))),
                        new PercentTieredProvisionProfileAdjuster(-18.4),
                        new RoundingTieredProvisionProfileAdjuster(0.05))),
                new ArrayList<>(),
                0.6,
                64616.0);
    }
}

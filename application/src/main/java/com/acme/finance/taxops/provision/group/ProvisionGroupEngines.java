package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionGroupEngines {
    private ProvisionGroupEngines() {}

    public static ProvisionGroupEngine defaultProvisionGroupEngine() {
        return new ProvisionGroupEngine(
                new ArrayList<>(List.of(
                        new CapProvisionGroupAdjuster(1276.0),
                        new PercentProvisionGroupAdjuster(13.2),
                        new RoundingProvisionGroupAdjuster(0.1),
                        new ProvisionGroupBudgetOffsetAdjuster(1.6),
                        new TieredProvisionGroupAdjuster(
                                new ArrayList<>(List.of(7439.0, 9324.0)),
                                new ArrayList<>(List.of(0.85, 1.09))))),
                new ArrayList<>(),
                0.5,
                87968.1);
    }
}

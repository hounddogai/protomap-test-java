package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryScenarioAuditEngines {
    private PrimaryScenarioAuditEngines() {}

    public static PrimaryScenarioAuditEngine defaultPrimaryScenarioAuditEngine(Registry flags) {
        return new PrimaryScenarioAuditEngine(
                new ArrayList<>(List.of(
                        new TieredPrimaryScenarioAuditAdjuster(
                                new ArrayList<>(List.of(1542.0, 6418.0)),
                                new ArrayList<>(List.of(1.04, 1.05))),
                        new FlaggedPrimaryScenarioAuditAdjuster(flags, "primary-scenario-audit-default", 0.1),
                        new CapPrimaryScenarioAuditAdjuster(25025.0),
                        new MinimumPrimaryScenarioAuditAdjuster(16.3))),
                new ArrayList<>(),
                2.2,
                41903.8);
    }
}

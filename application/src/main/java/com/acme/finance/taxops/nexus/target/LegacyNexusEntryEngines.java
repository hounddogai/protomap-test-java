package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyNexusEntryEngines {
    private LegacyNexusEntryEngines() {}

    public static LegacyNexusEntryEngine defaultLegacyNexusEntryEngine() {
        return new LegacyNexusEntryEngine(
                new ArrayList<>(List.of(
                        new MinimumLegacyNexusEntryAdjuster(45.5),
                        new CapLegacyNexusEntryAdjuster(33207.0),
                        new SourceLegacyNexusEntryAdjuster(new HashMap<>(Map.of("north", 0.89))),
                        new RoundingLegacyNexusEntryAdjuster(1.0))),
                new ArrayList<>(),
                3.5,
                40692.3);
    }
}

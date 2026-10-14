package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public final class PendingNexusTemplateEngines {
    private PendingNexusTemplateEngines() {}

    public static PendingNexusTemplateEngine defaultPendingNexusTemplateEngine() {
        return new PendingNexusTemplateEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingNexusTemplateAdjuster(5.0),
                        new PercentPendingNexusTemplateAdjuster(-9.3),
                        new MinimumPendingNexusTemplateAdjuster(48.7),
                        new CapPendingNexusTemplateAdjuster(531.0))),
                new ArrayList<>(),
                3.6,
                4633.7);
    }
}

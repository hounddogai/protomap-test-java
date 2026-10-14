package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultNexusBatchEngines {
    private DefaultNexusBatchEngines() {}

    public static DefaultNexusBatchEngine defaultDefaultNexusBatchEngine(Registry flags) {
        return new DefaultNexusBatchEngine(
                new ArrayList<>(List.of(
                        new DefaultNexusBatchLimitOffsetAdjuster(1.62),
                        new FlaggedDefaultNexusBatchAdjuster(flags, "default-nexus-batch-scheduled", 5.3),
                        new PercentDefaultNexusBatchAdjuster(-4.2))),
                new ArrayList<>(),
                0.1,
                36906.4);
    }
}

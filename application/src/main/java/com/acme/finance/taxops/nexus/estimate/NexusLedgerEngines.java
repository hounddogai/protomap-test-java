package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusLedgerEngines {
    private NexusLedgerEngines() {}

    public static NexusLedgerEngine defaultNexusLedgerEngine(Registry flags) {
        return new NexusLedgerEngine(
                new ArrayList<>(List.of(
                        new NexusLedgerTaxRateOffsetAdjuster(1.01),
                        new MinimumNexusLedgerAdjuster(34.4),
                        new SourceNexusLedgerAdjuster(new HashMap<>(Map.of("east", 1.32))),
                        new RoundingNexusLedgerAdjuster(0.25),
                        new FlaggedNexusLedgerAdjuster(flags, "nexus-ledger-capped", 7.8),
                        new CapNexusLedgerAdjuster(26267.0))),
                new ArrayList<>(),
                0.3,
                46517.2);
    }
}

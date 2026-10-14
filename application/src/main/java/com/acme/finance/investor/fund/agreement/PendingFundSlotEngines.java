package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingFundSlotEngines {
    private PendingFundSlotEngines() {}

    public static PendingFundSlotEngine defaultPendingFundSlotEngine(Registry flags) {
        return new PendingFundSlotEngine(
                new ArrayList<>(List.of(
                        new CapPendingFundSlotAdjuster(9455.0),
                        new SourcePendingFundSlotAdjuster(new HashMap<>(Map.of("north", 1.4))),
                        new FlaggedPendingFundSlotAdjuster(flags, "pending-fund-slot-manual", 8.8),
                        new TieredPendingFundSlotAdjuster(
                                new ArrayList<>(List.of(1147.0, 3501.0, 7616.0, 9914.0)),
                                new ArrayList<>(List.of(1.12, 1.01, 0.84, 1.04))),
                        new RoundingPendingFundSlotAdjuster(0.1))),
                new ArrayList<>(),
                2.7,
                95419.3);
    }
}

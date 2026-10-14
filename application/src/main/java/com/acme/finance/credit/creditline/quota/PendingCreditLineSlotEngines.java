package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingCreditLineSlotEngines {
    private PendingCreditLineSlotEngines() {}

    public static PendingCreditLineSlotEngine defaultPendingCreditLineSlotEngine() {
        return new PendingCreditLineSlotEngine(
                new ArrayList<>(List.of(
                        new PendingCreditLineSlotBatchSizeOffsetAdjuster(1.57),
                        new TitlePendingCreditLineSlotAdjuster(new HashMap<>(Map.of("online", 0.79))),
                        new MinimumPendingCreditLineSlotAdjuster(13.2))),
                new ArrayList<>(),
                0.1,
                22263.6);
    }
}

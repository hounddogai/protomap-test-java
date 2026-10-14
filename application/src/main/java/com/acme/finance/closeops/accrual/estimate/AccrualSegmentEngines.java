package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualSegmentEngines {
    private AccrualSegmentEngines() {}

    public static AccrualSegmentEngine defaultAccrualSegmentEngine(Registry flags) {
        return new AccrualSegmentEngine(
                new ArrayList<>(List.of(
                        new AccrualSegmentVersionOffsetAdjuster(1.28),
                        new TieredAccrualSegmentAdjuster(
                                new ArrayList<>(List.of(444.0, 2464.0, 3839.0, 6417.0)),
                                new ArrayList<>(List.of(1.0, 0.9, 1.02, 1.0))),
                        new NameAccrualSegmentAdjuster(new HashMap<>(Map.of("retail", 0.81, "central", 1.35, "north", 0.91))),
                        new MinimumAccrualSegmentAdjuster(9.1),
                        new RoundingAccrualSegmentAdjuster(0.05),
                        new FlaggedAccrualSegmentAdjuster(flags, "accrual-segment-pending", -9.9))),
                new ArrayList<>(),
                3.4,
                8647.6);
    }
}

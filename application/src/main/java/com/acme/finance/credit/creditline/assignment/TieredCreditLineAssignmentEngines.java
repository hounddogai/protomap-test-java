package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredCreditLineAssignmentEngines {
    private TieredCreditLineAssignmentEngines() {}

    public static TieredCreditLineAssignmentEngine defaultTieredCreditLineAssignmentEngine(Registry flags) {
        return new TieredCreditLineAssignmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedTieredCreditLineAssignmentAdjuster(flags, "tiered-credit-line-assignment-primary", -6.9),
                        new TieredTieredCreditLineAssignmentAdjuster(
                                new ArrayList<>(List.of(1484.0, 1879.0, 5938.0, 8246.0)),
                                new ArrayList<>(List.of(0.84, 0.96, 1.08, 0.97))),
                        new TieredCreditLineAssignmentDiscountOffsetAdjuster(0.73),
                        new UnitTieredCreditLineAssignmentAdjuster(
                                new HashMap<>(Map.of("north", 0.76, "online", 0.7, "retail", 1.24))),
                        new CapTieredCreditLineAssignmentAdjuster(31172.0))),
                new ArrayList<>(),
                0.7,
                3316.6);
    }
}

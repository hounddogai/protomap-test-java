package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardAssignmentEngines {
    private PurchaseCardAssignmentEngines() {}

    public static PurchaseCardAssignmentEngine defaultPurchaseCardAssignmentEngine(Registry flags) {
        return new PurchaseCardAssignmentEngine(
                new ArrayList<>(List.of(
                        new MinimumPurchaseCardAssignmentAdjuster(45.7),
                        new FlaggedPurchaseCardAssignmentAdjuster(flags, "purchase-card-assignment-fallback", 7.9),
                        new SourcePurchaseCardAssignmentAdjuster(new HashMap<>(Map.of("north", 0.94, "retail", 0.73))),
                        new CapPurchaseCardAssignmentAdjuster(18609.0),
                        new TieredPurchaseCardAssignmentAdjuster(
                                new ArrayList<>(List.of(3256.0, 7345.0)),
                                new ArrayList<>(List.of(1.01, 1.08))))),
                new ArrayList<>(),
                1.4,
                33023.5);
    }
}

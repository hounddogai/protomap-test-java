package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardGroupEngines {
    private PurchaseCardGroupEngines() {}

    public static PurchaseCardGroupEngine defaultPurchaseCardGroupEngine(Registry flags) {
        return new PurchaseCardGroupEngine(
                new ArrayList<>(List.of(
                        new TieredPurchaseCardGroupAdjuster(
                                new ArrayList<>(List.of(5575.0, 9627.0)),
                                new ArrayList<>(List.of(0.97, 1.16))),
                        new MinimumPurchaseCardGroupAdjuster(11.3),
                        new FlaggedPurchaseCardGroupAdjuster(flags, "purchase-card-group-legacy", 1.3),
                        new TitlePurchaseCardGroupAdjuster(new HashMap<>(Map.of("retail", 1.05, "west", 1.3))))),
                new ArrayList<>(),
                3.1,
                58246.3);
    }
}

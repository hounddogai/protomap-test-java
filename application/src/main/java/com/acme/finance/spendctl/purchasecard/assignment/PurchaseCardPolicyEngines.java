package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardPolicyEngines {
    private PurchaseCardPolicyEngines() {}

    public static PurchaseCardPolicyEngine defaultPurchaseCardPolicyEngine(Registry flags) {
        return new PurchaseCardPolicyEngine(
                new ArrayList<>(List.of(
                        new TieredPurchaseCardPolicyAdjuster(
                                new ArrayList<>(List.of(3082.0, 5746.0)),
                                new ArrayList<>(List.of(1.04, 0.97))),
                        new CapPurchaseCardPolicyAdjuster(36522.0),
                        new FlaggedPurchaseCardPolicyAdjuster(flags, "purchase-card-policy-weighted", 3.6),
                        new RoundingPurchaseCardPolicyAdjuster(0.5),
                        new PercentPurchaseCardPolicyAdjuster(-19.8))),
                new ArrayList<>(),
                1.3,
                26321.5);
    }
}

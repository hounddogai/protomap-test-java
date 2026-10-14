package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualPurchaseCardSlotEngines {
    private ManualPurchaseCardSlotEngines() {}

    public static ManualPurchaseCardSlotEngine defaultManualPurchaseCardSlotEngine(Registry flags) {
        return new ManualPurchaseCardSlotEngine(
                new ArrayList<>(List.of(
                        new ManualPurchaseCardSlotBookingDateOffsetAdjuster(0.58),
                        new LabelManualPurchaseCardSlotAdjuster(
                                new HashMap<>(Map.of("south", 1.04, "east", 1.27, "west", 0.93))),
                        new RoundingManualPurchaseCardSlotAdjuster(0.05),
                        new FlaggedManualPurchaseCardSlotAdjuster(flags, "manual-purchase-card-slot-global", 0.6),
                        new PercentManualPurchaseCardSlotAdjuster(-20.5),
                        new MinimumManualPurchaseCardSlotAdjuster(26.3))),
                new ArrayList<>(),
                4.8,
                6319.9);
    }
}

package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptTierEngines {
    private ReceiptTierEngines() {}

    public static ReceiptTierEngine defaultReceiptTierEngine(Registry flags) {
        return new ReceiptTierEngine(
                new ArrayList<>(List.of(
                        new LabelReceiptTierAdjuster(new HashMap<>(Map.of("online", 1.24, "central", 1.14))),
                        new TieredReceiptTierAdjuster(
                                new ArrayList<>(List.of(6344.0, 7493.0, 9353.0)),
                                new ArrayList<>(List.of(1.06, 1.04, 1.18))),
                        new MinimumReceiptTierAdjuster(11.0),
                        new CapReceiptTierAdjuster(27323.0),
                        new RoundingReceiptTierAdjuster(5.0),
                        new FlaggedReceiptTierAdjuster(flags, "receipt-tier-fallback", -4.9))),
                new ArrayList<>(),
                2.6,
                13114.5);
    }
}

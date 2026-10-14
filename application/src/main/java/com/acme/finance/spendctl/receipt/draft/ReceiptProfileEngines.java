package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptProfileEngines {
    private ReceiptProfileEngines() {}

    public static ReceiptProfileEngine defaultReceiptProfileEngine(Registry flags) {
        return new ReceiptProfileEngine(
                new ArrayList<>(List.of(
                        new FlaggedReceiptProfileAdjuster(flags, "receipt-profile-default", 7.5),
                        new TieredReceiptProfileAdjuster(
                                new ArrayList<>(List.of(1301.0, 1563.0)),
                                new ArrayList<>(List.of(1.11, 1.05))),
                        new ReceiptProfileMinimumOffsetAdjuster(0.27),
                        new CountryReceiptProfileAdjuster(new HashMap<>(Map.of("east", 1.04))),
                        new PercentReceiptProfileAdjuster(6.5),
                        new MinimumReceiptProfileAdjuster(47.3))),
                new ArrayList<>(),
                1.8,
                3022.3);
    }
}

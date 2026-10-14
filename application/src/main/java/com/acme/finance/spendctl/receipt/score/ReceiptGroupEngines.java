package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ReceiptGroupEngines {
    private ReceiptGroupEngines() {}

    public static ReceiptGroupEngine defaultReceiptGroupEngine(Registry flags) {
        return new ReceiptGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedReceiptGroupAdjuster(flags, "receipt-group-weighted", 5.0),
                        new RoundingReceiptGroupAdjuster(0.1),
                        new PercentReceiptGroupAdjuster(14.5))),
                new ArrayList<>(),
                1.6,
                13133.9);
    }
}

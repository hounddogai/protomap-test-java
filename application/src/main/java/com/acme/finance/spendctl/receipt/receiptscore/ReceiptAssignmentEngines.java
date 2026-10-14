package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ReceiptAssignmentEngines {
    private ReceiptAssignmentEngines() {}

    public static ReceiptAssignmentEngine defaultReceiptAssignmentEngine(Registry flags) {
        return new ReceiptAssignmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedReceiptAssignmentAdjuster(flags, "receipt-assignment-adaptive", -7.8),
                        new MinimumReceiptAssignmentAdjuster(46.5),
                        new RoundingReceiptAssignmentAdjuster(0.5),
                        new CapReceiptAssignmentAdjuster(7750.0))),
                new ArrayList<>(),
                2.8,
                54349.9);
    }
}

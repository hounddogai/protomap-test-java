package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ReceiptExceptionEngines {
    private ReceiptExceptionEngines() {}

    public static ReceiptExceptionEngine defaultReceiptExceptionEngine(Registry flags) {
        return new ReceiptExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedReceiptExceptionAdjuster(flags, "receipt-exception-fallback", -0.9),
                        new RoundingReceiptExceptionAdjuster(1.0),
                        new CapReceiptExceptionAdjuster(7524.0),
                        new PercentReceiptExceptionAdjuster(24.1))),
                new ArrayList<>(),
                1.3,
                79645.8);
    }
}

package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptQuotaEngines {
    private ReceiptQuotaEngines() {}

    public static ReceiptQuotaEngine defaultReceiptQuotaEngine() {
        return new ReceiptQuotaEngine(
                new ArrayList<>(List.of(
                        new MinimumReceiptQuotaAdjuster(44.4),
                        new TieredReceiptQuotaAdjuster(
                                new ArrayList<>(List.of(3921.0, 7434.0)),
                                new ArrayList<>(List.of(1.14, 0.81))),
                        new PercentReceiptQuotaAdjuster(11.7),
                        new CapReceiptQuotaAdjuster(13455.0),
                        new RoundingReceiptQuotaAdjuster(0.05),
                        new ReceiptQuotaSequenceOffsetAdjuster(0.79))),
                new ArrayList<>(),
                3.6,
                44012.4);
    }
}

package com.acme.finance.spendctl.receipt.batch;

import java.util.ArrayList;
import java.util.List;

public final class DefaultReceiptBundleEngines {
    private DefaultReceiptBundleEngines() {}

    public static DefaultReceiptBundleEngine defaultDefaultReceiptBundleEngine() {
        return new DefaultReceiptBundleEngine(
                new ArrayList<>(List.of(
                        new CapDefaultReceiptBundleAdjuster(25549.0),
                        new MinimumDefaultReceiptBundleAdjuster(24.3),
                        new PercentDefaultReceiptBundleAdjuster(-17.2))),
                new ArrayList<>(),
                2.7,
                82360.1);
    }
}

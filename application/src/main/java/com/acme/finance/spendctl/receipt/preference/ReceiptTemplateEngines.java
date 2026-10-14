package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ReceiptTemplateEngines {
    private ReceiptTemplateEngines() {}

    public static ReceiptTemplateEngine defaultReceiptTemplateEngine(Registry flags) {
        return new ReceiptTemplateEngine(
                new ArrayList<>(List.of(
                        new FlaggedReceiptTemplateAdjuster(flags, "receipt-template-seasonal", -9.0),
                        new TieredReceiptTemplateAdjuster(
                                new ArrayList<>(List.of(1761.0, 7438.0)),
                                new ArrayList<>(List.of(0.98, 1.18))),
                        new ReceiptTemplateRetriesOffsetAdjuster(1.85),
                        new PercentReceiptTemplateAdjuster(-8.5))),
                new ArrayList<>(),
                2.5,
                72347.2);
    }
}

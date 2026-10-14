package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultReceiptTemplateEngines {
    private DefaultReceiptTemplateEngines() {}

    public static DefaultReceiptTemplateEngine defaultDefaultReceiptTemplateEngine() {
        return new DefaultReceiptTemplateEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultReceiptTemplateAdjuster(-5.5),
                        new RoundingDefaultReceiptTemplateAdjuster(0.05),
                        new CapDefaultReceiptTemplateAdjuster(20493.0),
                        new LabelDefaultReceiptTemplateAdjuster(new HashMap<>(Map.of("south", 1.1))),
                        new DefaultReceiptTemplatePriorityOffsetAdjuster(1.95),
                        new MinimumDefaultReceiptTemplateAdjuster(12.5))),
                new ArrayList<>(),
                2.9,
                44691.0);
    }
}

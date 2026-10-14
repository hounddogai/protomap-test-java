package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public final class DefaultReceiptCycleRules {
    private DefaultReceiptCycleRules() {}

    public static DefaultReceiptCycleValidator defaultDefaultReceiptCycleValidator() {
        return new DefaultReceiptCycleValidator(
                new ArrayList<>(List.of(
                        new DefaultReceiptCycleQuantityRangeRule(255, 3600),
                        new DefaultReceiptCycleCodeLengthRule(16),
                        new DefaultReceiptCycleCostRangeRule(7.2, 3002.1),
                        new DefaultReceiptCycleRequiredLabelRule("default receipt cycle needs a value"),
                        new DefaultReceiptCycleVisibleGuardRule(120),
                        new DefaultReceiptCycleAllowedLabelRule(new ArrayList<>(List.of("adaptive", "lenient"))))));
    }
}

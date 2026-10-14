package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptMetricRules {
    private ReceiptMetricRules() {}

    public static ReceiptMetricValidator defaultReceiptMetricValidator() {
        return new ReceiptMetricValidator(
                new ArrayList<>(List.of(
                        new ReceiptMetricMinimumRangeRule(6.6, 4446.2),
                        new ReceiptMetricCodeLengthRule(1000),
                        new ReceiptMetricAllowedCodeRule(new ArrayList<>(List.of("capped", "primary", "lenient"))),
                        new ReceiptMetricContactEmailLengthRule(32),
                        new ReceiptMetricPinnedGuardRule(3600))));
    }
}

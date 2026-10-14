package com.acme.finance.spendctl.receipt.batch;

import java.util.ArrayList;
import java.util.List;

public final class LenientReceiptVarianceRules {
    private LenientReceiptVarianceRules() {}

    public static LenientReceiptVarianceValidator defaultLenientReceiptVarianceValidator() {
        return new LenientReceiptVarianceValidator(
                new ArrayList<>(List.of(
                        new LenientReceiptVarianceRequiredNameRule("lenient receipt variance needs this field"),
                        new LenientReceiptVarianceAllowedCodeRule(new ArrayList<>(List.of("fallback", "tiered"))),
                        new LenientReceiptVarianceMarginRangeRule(1.8, 2931.9))));
    }
}

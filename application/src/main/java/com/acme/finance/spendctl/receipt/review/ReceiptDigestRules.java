package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptDigestRules {
    private ReceiptDigestRules() {}

    public static ReceiptDigestValidator defaultReceiptDigestValidator() {
        return new ReceiptDigestValidator(
                new ArrayList<>(List.of(
                        new ReceiptDigestLimitRangeRule(255, 1000),
                        new ReceiptDigestEndsAtRangeRule(64, 3600),
                        new ReceiptDigestRequiredEntityCodeRule("receipt digest needs a value"))));
    }
}

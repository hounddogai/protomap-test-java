package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptNoticeRules {
    private ReceiptNoticeRules() {}

    public static ReceiptNoticeValidator defaultReceiptNoticeValidator() {
        return new ReceiptNoticeValidator(
                new ArrayList<>(List.of(
                        new ReceiptNoticeCodePrefixRule("REF"),
                        new ReceiptNoticeLocaleLengthRule(1000),
                        new ReceiptNoticeRequiredLocaleRule("receipt notice needs an entry"),
                        new ReceiptNoticeRatioRangeRule(2.5, 2931.4),
                        new ReceiptNoticeGraceDaysRangeRule(16, 64))));
    }
}

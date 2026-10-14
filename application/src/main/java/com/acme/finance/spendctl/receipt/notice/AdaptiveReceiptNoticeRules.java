package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveReceiptNoticeRules {
    private AdaptiveReceiptNoticeRules() {}

    public static AdaptiveReceiptNoticeValidator defaultAdaptiveReceiptNoticeValidator() {
        return new AdaptiveReceiptNoticeValidator(
                new ArrayList<>(List.of(
                        new AdaptiveReceiptNoticeRequiredCodeRule("adaptive receipt notice needs an entry"),
                        new AdaptiveReceiptNoticeNotesLengthRule(120),
                        new AdaptiveReceiptNoticeCodePrefixRule("Q"))));
    }
}

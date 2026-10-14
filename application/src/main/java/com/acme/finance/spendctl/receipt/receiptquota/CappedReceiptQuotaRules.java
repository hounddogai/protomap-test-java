package com.acme.finance.spendctl.receipt.receiptquota;

import java.util.ArrayList;
import java.util.List;

public final class CappedReceiptQuotaRules {
    private CappedReceiptQuotaRules() {}

    public static CappedReceiptQuotaValidator defaultCappedReceiptQuotaValidator() {
        return new CappedReceiptQuotaValidator(
                new ArrayList<>(List.of(
                        new CappedReceiptQuotaAllowedCodeRule(new ArrayList<>(List.of("global", "default", "global"))),
                        new CappedReceiptQuotaNameLengthRule(255),
                        new CappedReceiptQuotaCodePrefixRule("Q"))));
    }
}

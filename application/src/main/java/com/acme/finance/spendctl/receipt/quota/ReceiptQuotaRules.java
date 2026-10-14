package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptQuotaRules {
    private ReceiptQuotaRules() {}

    public static ReceiptQuotaValidator defaultReceiptQuotaValidator() {
        return new ReceiptQuotaValidator(
                new ArrayList<>(List.of(
                        new ReceiptQuotaRequiredPhoneRule("receipt quota needs this field"),
                        new ReceiptQuotaLabelLengthRule(255),
                        new ReceiptQuotaCodeLengthRule(16),
                        new ReceiptQuotaSequenceRangeRule(80, 3600),
                        new ReceiptQuotaValueDateRangeRule(16, 3600),
                        new ReceiptQuotaCodePrefixRule("REF"))));
    }
}

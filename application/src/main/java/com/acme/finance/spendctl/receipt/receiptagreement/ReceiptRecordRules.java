package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptRecordRules {
    private ReceiptRecordRules() {}

    public static ReceiptRecordValidator defaultReceiptRecordValidator() {
        return new ReceiptRecordValidator(
                new ArrayList<>(List.of(
                        new ReceiptRecordCodeLengthRule(3600),
                        new ReceiptRecordPhoneLengthRule(32),
                        new ReceiptRecordRequiredChannelRule("receipt record needs an entry"))));
    }
}

package com.acme.finance.spendctl.receipt.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptClaimRules {
    private ReceiptClaimRules() {}

    public static ReceiptClaimValidator defaultReceiptClaimValidator() {
        return new ReceiptClaimValidator(
                new ArrayList<>(List.of(
                        new ReceiptClaimCodePrefixRule("X"),
                        new ReceiptClaimRequiredCodeRule("receipt claim needs an entry"),
                        new ReceiptClaimRequiredTitleRule("receipt claim needs an entry"),
                        new ReceiptClaimCodeLengthRule(1000))));
    }
}

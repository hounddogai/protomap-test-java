package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptMappingRules {
    private ReceiptMappingRules() {}

    public static ReceiptMappingValidator defaultReceiptMappingValidator() {
        return new ReceiptMappingValidator(
                new ArrayList<>(List.of(
                        new ReceiptMappingCodePrefixRule("X"),
                        new ReceiptMappingCodeLengthRule(80),
                        new ReceiptMappingRequiredLabelRule("receipt mapping needs this field"),
                        new ReceiptMappingGlAccountLengthRule(64),
                        new ReceiptMappingRequiredCounterpartyRule("receipt mapping needs this field"))));
    }
}

package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardMappingRules {
    private PurchaseCardMappingRules() {}

    public static PurchaseCardMappingValidator defaultPurchaseCardMappingValidator() {
        return new PurchaseCardMappingValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardMappingLabelLengthRule(3600),
                        new PurchaseCardMappingApprovedGuardRule(1000),
                        new PurchaseCardMappingCodePrefixRule("X"),
                        new PurchaseCardMappingWindowDaysRangeRule(120, 3600),
                        new PurchaseCardMappingCodeLengthRule(64))));
    }
}

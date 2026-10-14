package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardMilestoneRules {
    private PurchaseCardMilestoneRules() {}

    public static PurchaseCardMilestoneValidator defaultPurchaseCardMilestoneValidator() {
        return new PurchaseCardMilestoneValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardMilestoneCodePrefixRule("REF"),
                        new PurchaseCardMilestoneTitleLengthRule(255),
                        new PurchaseCardMilestoneRequiredCountryRule("purchase card milestone needs a value"))));
    }
}

package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public final class RegionalPurchaseCardMilestoneRules {
    private RegionalPurchaseCardMilestoneRules() {}

    public static RegionalPurchaseCardMilestoneValidator defaultRegionalPurchaseCardMilestoneValidator() {
        return new RegionalPurchaseCardMilestoneValidator(
                new ArrayList<>(List.of(
                        new RegionalPurchaseCardMilestoneCodeLengthRule(120),
                        new RegionalPurchaseCardMilestoneRequiredCodeRule("regional purchase card milestone needs this field"),
                        new RegionalPurchaseCardMilestoneLabelLengthRule(64),
                        new RegionalPurchaseCardMilestoneUnitLengthRule(3600))));
    }
}

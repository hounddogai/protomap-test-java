package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePurchaseCardMilestoneRules {
    private AdaptivePurchaseCardMilestoneRules() {}

    public static AdaptivePurchaseCardMilestoneValidator defaultAdaptivePurchaseCardMilestoneValidator() {
        return new AdaptivePurchaseCardMilestoneValidator(
                new ArrayList<>(List.of(
                        new AdaptivePurchaseCardMilestoneRequiredNameRule("adaptive purchase card milestone needs a value"),
                        new AdaptivePurchaseCardMilestoneRequiredCodeRule("adaptive purchase card milestone needs this field"),
                        new AdaptivePurchaseCardMilestoneNameLengthRule(16),
                        new AdaptivePurchaseCardMilestoneRequiredCategoryRule("adaptive purchase card milestone needs an entry"),
                        new AdaptivePurchaseCardMilestoneApprovalLimitRangeRule(1.2, 687.6))));
    }
}

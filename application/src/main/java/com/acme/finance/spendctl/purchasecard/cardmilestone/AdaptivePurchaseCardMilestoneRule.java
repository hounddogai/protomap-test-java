package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.List;

/** A rule a adaptive purchase card milestone must pass. Check returns its problems, or none. */
public interface AdaptivePurchaseCardMilestoneRule {
    List<String> check(AdaptivePurchaseCardMilestone item);
}

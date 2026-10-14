package com.acme.finance.spendctl.purchasecard.review;

import java.util.List;

/** A rule a purchase card milestone must pass. Check returns its problems, or none. */
public interface PurchaseCardMilestoneRule {
    List<String> check(PurchaseCardMilestone item);
}

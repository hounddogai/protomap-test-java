package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.List;

/** A rule a regional purchase card milestone must pass. Check returns its problems, or none. */
public interface RegionalPurchaseCardMilestoneRule {
    List<String> check(RegionalPurchaseCardMilestone item);
}

package com.acme.finance.spendctl.purchasecard.plan;

import java.util.List;

/** A rule a purchase card plan must pass. Check returns its problems, or none. */
public interface PurchaseCardPlanRule {
    List<String> check(PurchaseCardPlan item);
}

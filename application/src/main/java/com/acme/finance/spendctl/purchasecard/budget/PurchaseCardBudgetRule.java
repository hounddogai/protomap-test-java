package com.acme.finance.spendctl.purchasecard.budget;

import java.util.List;

/** A rule a purchase card budget must pass. Check returns its problems, or none. */
public interface PurchaseCardBudgetRule {
    List<String> check(PurchaseCardBudget item);
}

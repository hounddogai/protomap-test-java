package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.List;

/** A rule a weighted purchase card allocation must pass. Check returns its problems, or none. */
public interface WeightedPurchaseCardAllocationRule {
    List<String> check(WeightedPurchaseCardAllocation item);
}

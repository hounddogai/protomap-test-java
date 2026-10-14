package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.List;

/** A rule a batched purchase card assignment must pass. Check returns its problems, or none. */
public interface BatchedPurchaseCardAssignmentRule {
    List<String> check(BatchedPurchaseCardAssignment item);
}

package com.acme.finance.spendctl.purchasecard.claim;

import java.util.List;

/** A rule a batched purchase card adjustment must pass. Check returns its problems, or none. */
public interface BatchedPurchaseCardAdjustmentRule {
    List<String> check(BatchedPurchaseCardAdjustment item);
}

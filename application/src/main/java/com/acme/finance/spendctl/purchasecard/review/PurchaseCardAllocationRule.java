package com.acme.finance.spendctl.purchasecard.review;

import java.util.List;

/** A rule a purchase card allocation must pass. Check returns its problems, or none. */
public interface PurchaseCardAllocationRule {
    List<String> check(PurchaseCardAllocation item);
}

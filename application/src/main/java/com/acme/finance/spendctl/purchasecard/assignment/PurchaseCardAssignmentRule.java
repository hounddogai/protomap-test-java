package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.List;

/** A rule a purchase card assignment must pass. Check returns its problems, or none. */
public interface PurchaseCardAssignmentRule {
    List<String> check(PurchaseCardAssignment item);
}

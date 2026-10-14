package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.List;

/** A rule a purchase card policy must pass. Check returns its problems, or none. */
public interface PurchaseCardPolicyRule {
    List<String> check(PurchaseCardPolicy item);
}

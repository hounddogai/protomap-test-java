package com.acme.finance.spendctl.purchasecard.policy;

import java.util.List;

/** A rule a pending purchase card policy must pass. Check returns its problems, or none. */
public interface PendingPurchaseCardPolicyRule {
    List<String> check(PendingPurchaseCardPolicy item);
}

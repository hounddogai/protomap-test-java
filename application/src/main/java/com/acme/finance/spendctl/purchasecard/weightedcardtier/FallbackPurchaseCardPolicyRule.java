package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.List;

/** A rule a fallback purchase card policy must pass. Check returns its problems, or none. */
public interface FallbackPurchaseCardPolicyRule {
    List<String> check(FallbackPurchaseCardPolicy item);
}

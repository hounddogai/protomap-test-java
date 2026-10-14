package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.List;

/** A rule a fallback purchase card tier must pass. Check returns its problems, or none. */
public interface FallbackPurchaseCardTierRule {
    List<String> check(FallbackPurchaseCardTier item);
}

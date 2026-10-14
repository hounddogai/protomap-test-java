package com.acme.finance.spendctl.purchasecard.tier;

import java.util.List;

/** A rule a purchase card tier must pass. Check returns its problems, or none. */
public interface PurchaseCardTierRule {
    List<String> check(PurchaseCardTier item);
}

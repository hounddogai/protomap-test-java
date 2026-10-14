package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.List;

/** A rule a regional purchase card adjustment must pass. Check returns its problems, or none. */
public interface RegionalPurchaseCardAdjustmentRule {
    List<String> check(RegionalPurchaseCardAdjustment item);
}

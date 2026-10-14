package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.List;

/** A rule a seasonal purchase card profile must pass. Check returns its problems, or none. */
public interface SeasonalPurchaseCardProfileRule {
    List<String> check(SeasonalPurchaseCardProfile item);
}

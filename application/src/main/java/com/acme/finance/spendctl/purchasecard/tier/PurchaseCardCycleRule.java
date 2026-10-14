package com.acme.finance.spendctl.purchasecard.tier;

import java.util.List;

/** A rule a purchase card cycle must pass. Check returns its problems, or none. */
public interface PurchaseCardCycleRule {
    List<String> check(PurchaseCardCycle item);
}

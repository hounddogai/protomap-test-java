package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.List;

/** A rule a purchase card window must pass. Check returns its problems, or none. */
public interface PurchaseCardWindowRule {
    List<String> check(PurchaseCardWindow item);
}

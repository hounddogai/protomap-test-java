package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.List;

/** A rule a purchase card target must pass. Check returns its problems, or none. */
public interface PurchaseCardTargetRule {
    List<String> check(PurchaseCardTarget item);
}

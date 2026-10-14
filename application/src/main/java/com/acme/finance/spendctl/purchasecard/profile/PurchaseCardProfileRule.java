package com.acme.finance.spendctl.purchasecard.profile;

import java.util.List;

/** A rule a purchase card profile must pass. Check returns its problems, or none. */
public interface PurchaseCardProfileRule {
    List<String> check(PurchaseCardProfile item);
}

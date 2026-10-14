package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.List;

/** A rule a purchase card rule must pass. Check returns its problems, or none. */
public interface PurchaseCardRuleRule {
    List<String> check(PurchaseCardRule item);
}

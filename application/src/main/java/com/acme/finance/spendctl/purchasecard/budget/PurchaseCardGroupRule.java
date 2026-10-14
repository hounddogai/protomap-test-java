package com.acme.finance.spendctl.purchasecard.budget;

import java.util.List;

/** A rule a purchase card group must pass. Check returns its problems, or none. */
public interface PurchaseCardGroupRule {
    List<String> check(PurchaseCardGroup item);
}

package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.List;

/** A rule a purchase card variance must pass. Check returns its problems, or none. */
public interface PurchaseCardVarianceRule {
    List<String> check(PurchaseCardVariance item);
}

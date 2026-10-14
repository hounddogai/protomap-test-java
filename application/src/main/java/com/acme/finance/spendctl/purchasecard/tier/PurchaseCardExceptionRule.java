package com.acme.finance.spendctl.purchasecard.tier;

import java.util.List;

/** A rule a purchase card exception must pass. Check returns its problems, or none. */
public interface PurchaseCardExceptionRule {
    List<String> check(PurchaseCardException item);
}

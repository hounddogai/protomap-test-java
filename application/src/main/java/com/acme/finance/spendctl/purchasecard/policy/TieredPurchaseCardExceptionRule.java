package com.acme.finance.spendctl.purchasecard.policy;

import java.util.List;

/** A rule a tiered purchase card exception must pass. Check returns its problems, or none. */
public interface TieredPurchaseCardExceptionRule {
    List<String> check(TieredPurchaseCardException item);
}

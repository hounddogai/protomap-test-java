package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.List;

/** A rule a adaptive purchase card exception must pass. Check returns its problems, or none. */
public interface AdaptivePurchaseCardExceptionRule {
    List<String> check(AdaptivePurchaseCardException item);
}

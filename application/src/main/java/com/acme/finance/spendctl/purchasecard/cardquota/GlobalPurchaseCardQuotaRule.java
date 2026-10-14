package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.List;

/** A rule a global purchase card quota must pass. Check returns its problems, or none. */
public interface GlobalPurchaseCardQuotaRule {
    List<String> check(GlobalPurchaseCardQuota item);
}

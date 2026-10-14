package com.acme.finance.spendctl.purchasecard.policy;

import java.util.List;

/** A rule a global purchase card metric must pass. Check returns its problems, or none. */
public interface GlobalPurchaseCardMetricRule {
    List<String> check(GlobalPurchaseCardMetric item);
}

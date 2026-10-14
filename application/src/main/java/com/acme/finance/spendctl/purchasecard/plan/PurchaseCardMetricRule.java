package com.acme.finance.spendctl.purchasecard.plan;

import java.util.List;

/** A rule a purchase card metric must pass. Check returns its problems, or none. */
public interface PurchaseCardMetricRule {
    List<String> check(PurchaseCardMetric item);
}

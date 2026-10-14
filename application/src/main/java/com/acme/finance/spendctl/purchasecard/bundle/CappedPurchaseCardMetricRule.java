package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.List;

/** A rule a capped purchase card metric must pass. Check returns its problems, or none. */
public interface CappedPurchaseCardMetricRule {
    List<String> check(CappedPurchaseCardMetric item);
}

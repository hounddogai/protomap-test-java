package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.List;

/** A rule a weighted purchase card bundle must pass. Check returns its problems, or none. */
public interface WeightedPurchaseCardBundleRule {
    List<String> check(WeightedPurchaseCardBundle item);
}

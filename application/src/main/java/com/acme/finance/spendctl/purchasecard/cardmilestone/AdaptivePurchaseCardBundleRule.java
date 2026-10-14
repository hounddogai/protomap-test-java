package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.List;

/** A rule a adaptive purchase card bundle must pass. Check returns its problems, or none. */
public interface AdaptivePurchaseCardBundleRule {
    List<String> check(AdaptivePurchaseCardBundle item);
}

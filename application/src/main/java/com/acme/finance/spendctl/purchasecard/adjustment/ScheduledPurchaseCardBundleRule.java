package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.List;

/** A rule a scheduled purchase card bundle must pass. Check returns its problems, or none. */
public interface ScheduledPurchaseCardBundleRule {
    List<String> check(ScheduledPurchaseCardBundle item);
}

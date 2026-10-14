package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.List;

/** A rule a scheduled purchase card summary must pass. Check returns its problems, or none. */
public interface ScheduledPurchaseCardSummaryRule {
    List<String> check(ScheduledPurchaseCardSummary item);
}

package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.List;

/** A rule a primary purchase card schedule must pass. Check returns its problems, or none. */
public interface PrimaryPurchaseCardScheduleRule {
    List<String> check(PrimaryPurchaseCardSchedule item);
}

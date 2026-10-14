package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.List;

/** A rule a purchase card schedule must pass. Check returns its problems, or none. */
public interface PurchaseCardScheduleRule {
    List<String> check(PurchaseCardSchedule item);
}

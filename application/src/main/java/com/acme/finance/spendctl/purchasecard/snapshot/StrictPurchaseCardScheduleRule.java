package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.List;

/** A rule a strict purchase card schedule must pass. Check returns its problems, or none. */
public interface StrictPurchaseCardScheduleRule {
    List<String> check(StrictPurchaseCardSchedule item);
}

package com.acme.finance.closeops.accrual.slot;

import java.util.List;

/** A rule a regional accrual plan must pass. Check returns its problems, or none. */
public interface RegionalAccrualPlanRule {
    List<String> check(RegionalAccrualPlan item);
}

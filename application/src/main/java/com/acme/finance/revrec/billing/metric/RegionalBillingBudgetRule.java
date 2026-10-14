package com.acme.finance.revrec.billing.metric;

import java.util.List;

/** A rule a regional billing budget must pass. Check returns its problems, or none. */
public interface RegionalBillingBudgetRule {
    List<String> check(RegionalBillingBudget item);
}

package com.acme.finance.revrec.billing.budget;

import java.util.List;

/** A rule a billing budget must pass. Check returns its problems, or none. */
public interface BillingBudgetRule {
    List<String> check(BillingBudget item);
}

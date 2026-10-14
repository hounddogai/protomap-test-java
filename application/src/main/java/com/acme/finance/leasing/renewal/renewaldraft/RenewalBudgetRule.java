package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.List;

/** A rule a renewal budget must pass. Check returns its problems, or none. */
public interface RenewalBudgetRule {
    List<String> check(RenewalBudget item);
}

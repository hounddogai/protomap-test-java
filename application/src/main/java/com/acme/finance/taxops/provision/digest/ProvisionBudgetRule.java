package com.acme.finance.taxops.provision.digest;

import java.util.List;

/** A rule a provision budget must pass. Check returns its problems, or none. */
public interface ProvisionBudgetRule {
    List<String> check(ProvisionBudget item);
}

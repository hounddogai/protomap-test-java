package com.acme.finance.taxops.nexus.budget;

import java.util.List;

/** A rule a nexus budget must pass. Check returns its problems, or none. */
public interface NexusBudgetRule {
    List<String> check(NexusBudget item);
}

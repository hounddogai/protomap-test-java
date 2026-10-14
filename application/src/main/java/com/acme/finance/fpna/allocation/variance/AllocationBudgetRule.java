package com.acme.finance.fpna.allocation.variance;

import java.util.List;

/** A rule a allocation budget must pass. Check returns its problems, or none. */
public interface AllocationBudgetRule {
    List<String> check(AllocationBudget item);
}

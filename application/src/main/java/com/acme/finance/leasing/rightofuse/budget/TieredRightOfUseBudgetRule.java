package com.acme.finance.leasing.rightofuse.budget;

import java.util.List;

/** A rule a tiered right of use budget must pass. Check returns its problems, or none. */
public interface TieredRightOfUseBudgetRule {
    List<String> check(TieredRightOfUseBudget item);
}

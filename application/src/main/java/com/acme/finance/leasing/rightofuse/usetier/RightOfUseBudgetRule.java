package com.acme.finance.leasing.rightofuse.usetier;

import java.util.List;

/** A rule a right of use budget must pass. Check returns its problems, or none. */
public interface RightOfUseBudgetRule {
    List<String> check(RightOfUseBudget item);
}

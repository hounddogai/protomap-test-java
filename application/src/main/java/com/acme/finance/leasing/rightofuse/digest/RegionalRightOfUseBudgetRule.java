package com.acme.finance.leasing.rightofuse.digest;

import java.util.List;

/** A rule a regional right of use budget must pass. Check returns its problems, or none. */
public interface RegionalRightOfUseBudgetRule {
    List<String> check(RegionalRightOfUseBudget item);
}

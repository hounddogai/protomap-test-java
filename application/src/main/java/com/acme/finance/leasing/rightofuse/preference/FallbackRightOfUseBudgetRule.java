package com.acme.finance.leasing.rightofuse.preference;

import java.util.List;

/** A rule a fallback right of use budget must pass. Check returns its problems, or none. */
public interface FallbackRightOfUseBudgetRule {
    List<String> check(FallbackRightOfUseBudget item);
}

package com.acme.finance.fpna.variance.recorditem;

import java.util.List;

/** A rule a variance budget must pass. Check returns its problems, or none. */
public interface VarianceBudgetRule {
    List<String> check(VarianceBudget item);
}

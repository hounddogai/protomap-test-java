package com.acme.finance.cashmgmt.sweep.score;

import java.util.List;

/** A rule a sweep budget must pass. Check returns its problems, or none. */
public interface SweepBudgetRule {
    List<String> check(SweepBudget item);
}

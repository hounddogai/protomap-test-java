package com.acme.finance.revrec.schedule.notice;

import java.util.List;

/** A rule a schedule budget must pass. Check returns its problems, or none. */
public interface ScheduleBudgetRule {
    List<String> check(ScheduleBudget item);
}

package com.acme.finance.closeops.periodclose.budget;

import java.util.List;

/** A rule a period close score must pass. Check returns its problems, or none. */
public interface PeriodCloseScoreRule {
    List<String> check(PeriodCloseScore item);
}

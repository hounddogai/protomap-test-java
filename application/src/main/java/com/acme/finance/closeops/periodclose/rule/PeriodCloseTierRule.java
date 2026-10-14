package com.acme.finance.closeops.periodclose.rule;

import java.util.List;

/** A rule a period close tier must pass. Check returns its problems, or none. */
public interface PeriodCloseTierRule {
    List<String> check(PeriodCloseTier item);
}

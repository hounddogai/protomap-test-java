package com.acme.finance.closeops.periodclose.rule;

import java.util.List;

/** A rule a period close rule must pass. Check returns its problems, or none. */
public interface PeriodCloseRuleRule {
    List<String> check(PeriodCloseRule item);
}

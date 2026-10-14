package com.acme.finance.closeops.periodclose.closerule;

import java.util.List;

/** A rule a capped period close rule must pass. Check returns its problems, or none. */
public interface CappedPeriodCloseRuleRule {
    List<String> check(CappedPeriodCloseRule item);
}

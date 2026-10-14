package com.acme.finance.spendctl.spendlimit.rule;

import java.util.List;

/** A rule a spend limit schedule must pass. Check returns its problems, or none. */
public interface SpendLimitScheduleRule {
    List<String> check(SpendLimitSchedule item);
}

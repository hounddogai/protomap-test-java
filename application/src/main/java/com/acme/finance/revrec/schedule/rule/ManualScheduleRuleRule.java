package com.acme.finance.revrec.schedule.rule;

import java.util.List;

/** A rule a manual schedule rule must pass. Check returns its problems, or none. */
public interface ManualScheduleRuleRule {
    List<String> check(ManualScheduleRule item);
}

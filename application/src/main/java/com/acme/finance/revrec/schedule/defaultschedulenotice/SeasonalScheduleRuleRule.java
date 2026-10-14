package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.List;

/** A rule a seasonal schedule rule must pass. Check returns its problems, or none. */
public interface SeasonalScheduleRuleRule {
    List<String> check(SeasonalScheduleRule item);
}

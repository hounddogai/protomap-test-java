package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.List;

/** A rule a seasonal schedule notice must pass. Check returns its problems, or none. */
public interface SeasonalScheduleNoticeRule {
    List<String> check(SeasonalScheduleNotice item);
}

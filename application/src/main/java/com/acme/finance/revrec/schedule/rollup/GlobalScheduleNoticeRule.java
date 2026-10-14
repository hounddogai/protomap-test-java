package com.acme.finance.revrec.schedule.rollup;

import java.util.List;

/** A rule a global schedule notice must pass. Check returns its problems, or none. */
public interface GlobalScheduleNoticeRule {
    List<String> check(GlobalScheduleNotice item);
}

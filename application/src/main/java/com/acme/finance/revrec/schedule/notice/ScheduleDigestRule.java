package com.acme.finance.revrec.schedule.notice;

import java.util.List;

/** A rule a schedule digest must pass. Check returns its problems, or none. */
public interface ScheduleDigestRule {
    List<String> check(ScheduleDigest item);
}

package com.acme.finance.revrec.deferral.schedule;

import java.util.List;

/** A rule a deferral schedule must pass. Check returns its problems, or none. */
public interface DeferralScheduleRule {
    List<String> check(DeferralSchedule item);
}

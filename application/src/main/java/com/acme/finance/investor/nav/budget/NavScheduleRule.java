package com.acme.finance.investor.nav.budget;

import java.util.List;

/** A rule a nav schedule must pass. Check returns its problems, or none. */
public interface NavScheduleRule {
    List<String> check(NavSchedule item);
}

package com.acme.finance.investor.capitalcall.calltier;

import java.util.List;

/** A rule a capital call schedule must pass. Check returns its problems, or none. */
public interface CapitalCallScheduleRule {
    List<String> check(CapitalCallSchedule item);
}

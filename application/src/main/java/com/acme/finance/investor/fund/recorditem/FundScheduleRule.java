package com.acme.finance.investor.fund.recorditem;

import java.util.List;

/** A rule a fund schedule must pass. Check returns its problems, or none. */
public interface FundScheduleRule {
    List<String> check(FundSchedule item);
}

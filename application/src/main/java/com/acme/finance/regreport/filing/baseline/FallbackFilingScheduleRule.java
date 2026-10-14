package com.acme.finance.regreport.filing.baseline;

import java.util.List;

/** A rule a fallback filing schedule must pass. Check returns its problems, or none. */
public interface FallbackFilingScheduleRule {
    List<String> check(FallbackFilingSchedule item);
}

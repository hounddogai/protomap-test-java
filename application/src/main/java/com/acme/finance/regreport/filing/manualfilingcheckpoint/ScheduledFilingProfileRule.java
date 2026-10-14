package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.List;

/** A rule a scheduled filing profile must pass. Check returns its problems, or none. */
public interface ScheduledFilingProfileRule {
    List<String> check(ScheduledFilingProfile item);
}

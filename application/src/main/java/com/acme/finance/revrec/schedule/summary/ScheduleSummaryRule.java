package com.acme.finance.revrec.schedule.summary;

import java.util.List;

/** A rule a schedule summary must pass. Check returns its problems, or none. */
public interface ScheduleSummaryRule {
    List<String> check(ScheduleSummary item);
}

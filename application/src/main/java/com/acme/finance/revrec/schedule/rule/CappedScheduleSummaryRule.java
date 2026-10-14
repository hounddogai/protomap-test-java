package com.acme.finance.revrec.schedule.rule;

import java.util.List;

/** A rule a capped schedule summary must pass. Check returns its problems, or none. */
public interface CappedScheduleSummaryRule {
    List<String> check(CappedScheduleSummary item);
}

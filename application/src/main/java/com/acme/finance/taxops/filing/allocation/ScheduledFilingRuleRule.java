package com.acme.finance.taxops.filing.allocation;

import java.util.List;

/** A rule a scheduled filing rule must pass. Check returns its problems, or none. */
public interface ScheduledFilingRuleRule {
    List<String> check(ScheduledFilingRule item);
}

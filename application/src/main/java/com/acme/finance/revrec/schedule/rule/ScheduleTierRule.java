package com.acme.finance.revrec.schedule.rule;

import java.util.List;

/** A rule a schedule tier must pass. Check returns its problems, or none. */
public interface ScheduleTierRule {
    List<String> check(ScheduleTier item);
}

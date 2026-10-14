package com.acme.finance.revrec.schedule.rule;

import java.util.List;

/** A rule a adaptive schedule policy must pass. Check returns its problems, or none. */
public interface AdaptiveSchedulePolicyRule {
    List<String> check(AdaptiveSchedulePolicy item);
}

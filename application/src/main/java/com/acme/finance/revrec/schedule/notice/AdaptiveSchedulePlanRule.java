package com.acme.finance.revrec.schedule.notice;

import java.util.List;

/** A rule a adaptive schedule plan must pass. Check returns its problems, or none. */
public interface AdaptiveSchedulePlanRule {
    List<String> check(AdaptiveSchedulePlan item);
}

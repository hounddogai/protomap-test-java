package com.acme.finance.regreport.validation.proposal;

import java.util.List;

/** A rule a scheduled validation plan must pass. Check returns its problems, or none. */
public interface ScheduledValidationPlanRule {
    List<String> check(ScheduledValidationPlan item);
}

package com.acme.finance.regreport.validation.milestone;

import java.util.List;

/** A rule a validation milestone must pass. Check returns its problems, or none. */
public interface ValidationMilestoneRule {
    List<String> check(ValidationMilestone item);
}

package com.acme.finance.regreport.validation.segment;

import java.util.List;

/** A rule a adaptive validation schedule must pass. Check returns its problems, or none. */
public interface AdaptiveValidationScheduleRule {
    List<String> check(AdaptiveValidationSchedule item);
}

package com.acme.finance.regreport.validation.digest;

import java.util.List;

/** A rule a validation schedule must pass. Check returns its problems, or none. */
public interface ValidationScheduleRule {
    List<String> check(ValidationSchedule item);
}

package com.acme.finance.regreport.validation.validationmapping;

import java.util.List;

/** A rule a scheduled validation mapping must pass. Check returns its problems, or none. */
public interface ScheduledValidationMappingRule {
    List<String> check(ScheduledValidationMapping item);
}

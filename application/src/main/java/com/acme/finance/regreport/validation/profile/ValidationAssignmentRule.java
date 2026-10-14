package com.acme.finance.regreport.validation.profile;

import java.util.List;

/** A rule a validation assignment must pass. Check returns its problems, or none. */
public interface ValidationAssignmentRule {
    List<String> check(ValidationAssignment item);
}

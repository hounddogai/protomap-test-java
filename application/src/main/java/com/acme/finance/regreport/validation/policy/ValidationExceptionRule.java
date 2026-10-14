package com.acme.finance.regreport.validation.policy;

import java.util.List;

/** A rule a validation exception must pass. Check returns its problems, or none. */
public interface ValidationExceptionRule {
    List<String> check(ValidationException item);
}

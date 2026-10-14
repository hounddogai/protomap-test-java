package com.acme.finance.regreport.validation.group;

import java.util.List;

/** A rule a validation rule must pass. Check returns its problems, or none. */
public interface ValidationRuleRule {
    List<String> check(ValidationRule item);
}

package com.acme.finance.regreport.validation.validationtemplate;

import java.util.List;

/** A rule a rolling validation policy must pass. Check returns its problems, or none. */
public interface RollingValidationPolicyRule {
    List<String> check(RollingValidationPolicy item);
}

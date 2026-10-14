package com.acme.finance.regreport.validation.profile;

import java.util.List;

/** A rule a validation profile must pass. Check returns its problems, or none. */
public interface ValidationProfileRule {
    List<String> check(ValidationProfile item);
}

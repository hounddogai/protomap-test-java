package com.acme.finance.regreport.validation.target;

import java.util.List;

/** A rule a validation target must pass. Check returns its problems, or none. */
public interface ValidationTargetRule {
    List<String> check(ValidationTarget item);
}

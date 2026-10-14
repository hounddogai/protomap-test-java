package com.acme.finance.regreport.validation.target;

import java.util.List;

/** A rule a validation variance must pass. Check returns its problems, or none. */
public interface ValidationVarianceRule {
    List<String> check(ValidationVariance item);
}

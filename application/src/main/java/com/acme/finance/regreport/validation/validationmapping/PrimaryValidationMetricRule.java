package com.acme.finance.regreport.validation.validationmapping;

import java.util.List;

/** A rule a primary validation metric must pass. Check returns its problems, or none. */
public interface PrimaryValidationMetricRule {
    List<String> check(PrimaryValidationMetric item);
}

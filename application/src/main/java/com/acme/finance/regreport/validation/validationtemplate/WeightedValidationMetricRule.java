package com.acme.finance.regreport.validation.validationtemplate;

import java.util.List;

/** A rule a weighted validation metric must pass. Check returns its problems, or none. */
public interface WeightedValidationMetricRule {
    List<String> check(WeightedValidationMetric item);
}

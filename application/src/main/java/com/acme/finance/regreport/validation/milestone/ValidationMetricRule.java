package com.acme.finance.regreport.validation.milestone;

import java.util.List;

/** A rule a validation metric must pass. Check returns its problems, or none. */
public interface ValidationMetricRule {
    List<String> check(ValidationMetric item);
}

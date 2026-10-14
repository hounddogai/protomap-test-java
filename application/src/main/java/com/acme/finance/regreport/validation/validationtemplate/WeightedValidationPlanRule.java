package com.acme.finance.regreport.validation.validationtemplate;

import java.util.List;

/** A rule a weighted validation plan must pass. Check returns its problems, or none. */
public interface WeightedValidationPlanRule {
    List<String> check(WeightedValidationPlan item);
}

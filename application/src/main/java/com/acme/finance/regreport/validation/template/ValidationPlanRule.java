package com.acme.finance.regreport.validation.template;

import java.util.List;

/** A rule a validation plan must pass. Check returns its problems, or none. */
public interface ValidationPlanRule {
    List<String> check(ValidationPlan item);
}

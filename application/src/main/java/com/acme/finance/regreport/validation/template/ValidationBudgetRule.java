package com.acme.finance.regreport.validation.template;

import java.util.List;

/** A rule a validation budget must pass. Check returns its problems, or none. */
public interface ValidationBudgetRule {
    List<String> check(ValidationBudget item);
}

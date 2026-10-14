package com.acme.finance.regreport.validation.budget;

import java.util.List;

/** A rule a strict validation budget must pass. Check returns its problems, or none. */
public interface StrictValidationBudgetRule {
    List<String> check(StrictValidationBudget item);
}

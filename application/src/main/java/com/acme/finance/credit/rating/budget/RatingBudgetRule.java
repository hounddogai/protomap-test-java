package com.acme.finance.credit.rating.budget;

import java.util.List;

/** A rule a rating budget must pass. Check returns its problems, or none. */
public interface RatingBudgetRule {
    List<String> check(RatingBudget item);
}

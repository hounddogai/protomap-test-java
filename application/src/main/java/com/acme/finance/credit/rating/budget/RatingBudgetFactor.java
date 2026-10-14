package com.acme.finance.credit.rating.budget;

/** One step of the rating budget calculation. */
public interface RatingBudgetFactor {
    String describe();

    double adjust(RatingBudget item, double value);
}

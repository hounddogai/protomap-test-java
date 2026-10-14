package com.acme.finance.credit.rating.budget;

public final class RatingBudgets {
    private RatingBudgets() {}

    /** Starts a rating budget in status new. */
    public static RatingBudget newRatingBudget(String code, String title) {
        return new RatingBudget(code, title, 0, 0.0, 0.0, "", "", "", "", 0.0, RatingBudgetStatus.NEW);
    }
}

package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalPolicyBreachReviewViews {
    private SeasonalPolicyBreachReviewViews() {}

    public static SeasonalPolicyBreachReviewView toSeasonalPolicyBreachReviewView(SeasonalPolicyBreachReview item) {
        return new SeasonalPolicyBreachReviewView(
                item.getCode(),
                item.getTitle(),
                item.getName(),
                item.getReviewer(),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalPolicyBreachReviewView> toSeasonalPolicyBreachReviewViews(List<SeasonalPolicyBreachReview> items) {
        List<SeasonalPolicyBreachReviewView> views = new ArrayList<>();
        for (SeasonalPolicyBreachReview item : items) {
            views.add(toSeasonalPolicyBreachReviewView(item));
        }
        return views;
    }

    public static double sumSeasonalPolicyBreachReviewView(SeasonalPolicyBreachReviewView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedGraceDays;
    }
}

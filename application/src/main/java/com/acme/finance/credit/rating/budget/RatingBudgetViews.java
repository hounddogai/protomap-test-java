package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingBudgetViews {
    private RatingBudgetViews() {}

    public static RatingBudgetView toRatingBudgetView(RatingBudget item) {
        return new RatingBudgetView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getRegion(),
                Text.truncate(item.getDescription(), 64),
                item.getName(),
                Text.truncate(item.getContactEmail(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingBudgetView> toRatingBudgetViews(List<RatingBudget> items) {
        List<RatingBudgetView> views = new ArrayList<>();
        for (RatingBudget item : items) {
            views.add(toRatingBudgetView(item));
        }
        return views;
    }

    public static double sumRatingBudgetView(RatingBudgetView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedExpiresAt + parsedInterestRate + parsedFxRate;
    }
}

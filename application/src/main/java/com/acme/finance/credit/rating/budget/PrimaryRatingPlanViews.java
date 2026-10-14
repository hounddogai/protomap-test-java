package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryRatingPlanViews {
    private PrimaryRatingPlanViews() {}

    public static PrimaryRatingPlanView toPrimaryRatingPlanView(PrimaryRatingPlan item) {
        return new PrimaryRatingPlanView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getGlAccount(), 40),
                item.getTimezone(),
                item.getCategory(),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryRatingPlanView> toPrimaryRatingPlanViews(List<PrimaryRatingPlan> items) {
        List<PrimaryRatingPlanView> views = new ArrayList<>();
        for (PrimaryRatingPlan item : items) {
            views.add(toPrimaryRatingPlanView(item));
        }
        return views;
    }

    public static double sumPrimaryRatingPlanView(PrimaryRatingPlanView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedCost = Double.parseDouble(view.costText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return (double) parsedVersion + parsedCost + parsedInterestRate;
    }
}

package com.acme.finance.credit.rating.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveRatingAssignmentViews {
    private AdaptiveRatingAssignmentViews() {}

    public static AdaptiveRatingAssignmentView toAdaptiveRatingAssignmentView(AdaptiveRatingAssignment item) {
        return new AdaptiveRatingAssignmentView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveRatingAssignmentView> toAdaptiveRatingAssignmentViews(List<AdaptiveRatingAssignment> items) {
        List<AdaptiveRatingAssignmentView> views = new ArrayList<>();
        for (AdaptiveRatingAssignment item : items) {
            views.add(toAdaptiveRatingAssignmentView(item));
        }
        return views;
    }

    public static double sumAdaptiveRatingAssignmentView(AdaptiveRatingAssignmentView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedInterestRate + (double) parsedRetries + parsedMargin;
    }
}

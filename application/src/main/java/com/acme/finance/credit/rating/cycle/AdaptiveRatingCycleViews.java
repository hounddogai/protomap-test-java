package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveRatingCycleViews {
    private AdaptiveRatingCycleViews() {}

    public static AdaptiveRatingCycleView toAdaptiveRatingCycleView(AdaptiveRatingCycle item) {
        return new AdaptiveRatingCycleView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveRatingCycleView> toAdaptiveRatingCycleViews(List<AdaptiveRatingCycle> items) {
        List<AdaptiveRatingCycleView> views = new ArrayList<>();
        for (AdaptiveRatingCycle item : items) {
            views.add(toAdaptiveRatingCycleView(item));
        }
        return views;
    }

    public static double sumAdaptiveRatingCycleView(AdaptiveRatingCycleView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedApprovalLimit + parsedMinimum;
    }
}

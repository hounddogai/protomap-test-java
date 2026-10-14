package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveRatingPlanViews {
    private AdaptiveRatingPlanViews() {}

    public static AdaptiveRatingPlanView toAdaptiveRatingPlanView(AdaptiveRatingPlan item) {
        return new AdaptiveRatingPlanView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                item.getCategory(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getGraceDays()),
                item.getGlAccount(),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getInvoiceRef(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveRatingPlanView> toAdaptiveRatingPlanViews(List<AdaptiveRatingPlan> items) {
        List<AdaptiveRatingPlanView> views = new ArrayList<>();
        for (AdaptiveRatingPlan item : items) {
            views.add(toAdaptiveRatingPlanView(item));
        }
        return views;
    }

    public static double sumAdaptiveRatingPlanView(AdaptiveRatingPlanView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return (double) parsedBatchSize + (double) parsedGraceDays + parsedTaxRate;
    }
}

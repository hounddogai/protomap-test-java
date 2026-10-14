package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveRatingMappingViews {
    private AdaptiveRatingMappingViews() {}

    public static AdaptiveRatingMappingView toAdaptiveRatingMappingView(AdaptiveRatingMapping item) {
        return new AdaptiveRatingMappingView(
                item.getCode(),
                item.getName(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveRatingMappingView> toAdaptiveRatingMappingViews(List<AdaptiveRatingMapping> items) {
        List<AdaptiveRatingMappingView> views = new ArrayList<>();
        for (AdaptiveRatingMapping item : items) {
            views.add(toAdaptiveRatingMappingView(item));
        }
        return views;
    }

    public static double sumAdaptiveRatingMappingView(AdaptiveRatingMappingView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedApprovalLimit + (double) parsedBatchSize + (double) parsedUpdatedAt;
    }
}

package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveTemplateEstimateViews {
    private AdaptiveTemplateEstimateViews() {}

    public static AdaptiveTemplateEstimateView toAdaptiveTemplateEstimateView(AdaptiveTemplateEstimate item) {
        return new AdaptiveTemplateEstimateView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isArchived()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveTemplateEstimateView> toAdaptiveTemplateEstimateViews(List<AdaptiveTemplateEstimate> items) {
        List<AdaptiveTemplateEstimateView> views = new ArrayList<>();
        for (AdaptiveTemplateEstimate item : items) {
            views.add(toAdaptiveTemplateEstimateView(item));
        }
        return views;
    }

    public static double sumAdaptiveTemplateEstimateView(AdaptiveTemplateEstimateView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedInterestRate;
    }
}

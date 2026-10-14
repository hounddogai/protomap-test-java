package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveSchedulePlanViews {
    private AdaptiveSchedulePlanViews() {}

    public static AdaptiveSchedulePlanView toAdaptiveSchedulePlanView(AdaptiveSchedulePlan item) {
        return new AdaptiveSchedulePlanView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSegment(),
                String.valueOf(item.isActive()),
                item.getCurrency(),
                Integer.toString(item.getGraceDays()),
                item.getSource(),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveSchedulePlanView> toAdaptiveSchedulePlanViews(List<AdaptiveSchedulePlan> items) {
        List<AdaptiveSchedulePlanView> views = new ArrayList<>();
        for (AdaptiveSchedulePlan item : items) {
            views.add(toAdaptiveSchedulePlanView(item));
        }
        return views;
    }

    public static double sumAdaptiveSchedulePlanView(AdaptiveSchedulePlanView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedRate + (double) parsedValueDate + parsedPrincipal;
    }
}

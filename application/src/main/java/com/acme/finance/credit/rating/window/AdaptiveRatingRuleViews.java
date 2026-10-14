package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveRatingRuleViews {
    private AdaptiveRatingRuleViews() {}

    public static AdaptiveRatingRuleView toAdaptiveRatingRuleView(AdaptiveRatingRule item) {
        return new AdaptiveRatingRuleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getDurationMinutes()),
                item.getEntityCode(),
                item.getSegment(),
                Integer.toString(item.getCreatedAt()),
                item.getSummary(),
                Text.truncate(item.getTimezone(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveRatingRuleView> toAdaptiveRatingRuleViews(List<AdaptiveRatingRule> items) {
        List<AdaptiveRatingRuleView> views = new ArrayList<>();
        for (AdaptiveRatingRule item : items) {
            views.add(toAdaptiveRatingRuleView(item));
        }
        return views;
    }

    public static double sumAdaptiveRatingRuleView(AdaptiveRatingRuleView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedTenorDays + (double) parsedDurationMinutes + (double) parsedCreatedAt;
    }
}

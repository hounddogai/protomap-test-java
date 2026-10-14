package com.acme.finance.credit.rating.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingSummaryViews {
    private RatingSummaryViews() {}

    public static RatingSummaryView toRatingSummaryView(RatingSummary item) {
        return new RatingSummaryView(
                item.getCode(),
                item.getLabel(),
                item.getGlAccount(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getFiscalPeriod(),
                Text.truncate(item.getSegment(), 80),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingSummaryView> toRatingSummaryViews(List<RatingSummary> items) {
        List<RatingSummaryView> views = new ArrayList<>();
        for (RatingSummary item : items) {
            views.add(toRatingSummaryView(item));
        }
        return views;
    }

    public static double sumRatingSummaryView(RatingSummaryView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedMaximum;
    }
}

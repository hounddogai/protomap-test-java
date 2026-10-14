package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultPerformanceObligationMappingViews {
    private DefaultPerformanceObligationMappingViews() {}

    public static DefaultPerformanceObligationMappingView toDefaultPerformanceObligationMappingView(DefaultPerformanceObligationMapping item) {
        return new DefaultPerformanceObligationMappingView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getNotes(),
                item.getCategory(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getStartsAt()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultPerformanceObligationMappingView> toDefaultPerformanceObligationMappingViews(List<DefaultPerformanceObligationMapping> items) {
        List<DefaultPerformanceObligationMappingView> views = new ArrayList<>();
        for (DefaultPerformanceObligationMapping item : items) {
            views.add(toDefaultPerformanceObligationMappingView(item));
        }
        return views;
    }

    public static double sumDefaultPerformanceObligationMappingView(DefaultPerformanceObligationMappingView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedWindowDays + (double) parsedStartsAt;
    }
}

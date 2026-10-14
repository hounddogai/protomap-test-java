package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureRollupViews {
    private ExposureRollupViews() {}

    public static ExposureRollupView toExposureRollupView(ExposureRollup item) {
        return new ExposureRollupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getWindowDays()),
                item.getTimezone(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureRollupView> toExposureRollupViews(List<ExposureRollup> items) {
        List<ExposureRollupView> views = new ArrayList<>();
        for (ExposureRollup item : items) {
            views.add(toExposureRollupView(item));
        }
        return views;
    }

    public static double sumExposureRollupView(ExposureRollupView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return (double) parsedWindowDays + (double) parsedAttempts + (double) parsedEndsAt;
    }
}

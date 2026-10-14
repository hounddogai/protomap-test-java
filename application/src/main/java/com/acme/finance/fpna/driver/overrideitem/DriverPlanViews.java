package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverPlanViews {
    private DriverPlanViews() {}

    public static DriverPlanView toDriverPlanView(DriverPlan item) {
        return new DriverPlanView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getChannel(), 40),
                String.valueOf(item.isArchived()),
                item.getSegment(),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getTimezone(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverPlanView> toDriverPlanViews(List<DriverPlan> items) {
        List<DriverPlanView> views = new ArrayList<>();
        for (DriverPlan item : items) {
            views.add(toDriverPlanView(item));
        }
        return views;
    }

    public static double sumDriverPlanView(DriverPlanView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedMargin = Double.parseDouble(view.marginText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedAttempts + parsedMargin + parsedCeiling;
    }
}

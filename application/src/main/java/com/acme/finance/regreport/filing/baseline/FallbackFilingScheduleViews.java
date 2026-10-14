package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackFilingScheduleViews {
    private FallbackFilingScheduleViews() {}

    public static FallbackFilingScheduleView toFallbackFilingScheduleView(FallbackFilingSchedule item) {
        return new FallbackFilingScheduleView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getSummary(), 40),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackFilingScheduleView> toFallbackFilingScheduleViews(List<FallbackFilingSchedule> items) {
        List<FallbackFilingScheduleView> views = new ArrayList<>();
        for (FallbackFilingSchedule item : items) {
            views.add(toFallbackFilingScheduleView(item));
        }
        return views;
    }

    public static double sumFallbackFilingScheduleView(FallbackFilingScheduleView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedPriority + (double) parsedCreatedAt;
    }
}

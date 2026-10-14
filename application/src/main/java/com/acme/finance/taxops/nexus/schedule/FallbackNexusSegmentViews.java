package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackNexusSegmentViews {
    private FallbackNexusSegmentViews() {}

    public static FallbackNexusSegmentView toFallbackNexusSegmentView(FallbackNexusSegment item) {
        return new FallbackNexusSegmentView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getLocale(), 80),
                Integer.toString(item.getWindowDays()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackNexusSegmentView> toFallbackNexusSegmentViews(List<FallbackNexusSegment> items) {
        List<FallbackNexusSegmentView> views = new ArrayList<>();
        for (FallbackNexusSegment item : items) {
            views.add(toFallbackNexusSegmentView(item));
        }
        return views;
    }

    public static double sumFallbackNexusSegmentView(FallbackNexusSegmentView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedScore + parsedAmount + (double) parsedCapacity;
    }
}

package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnSegmentViews {
    private StatutoryReturnSegmentViews() {}

    public static StatutoryReturnSegmentView toStatutoryReturnSegmentView(StatutoryReturnSegment item) {
        return new StatutoryReturnSegmentView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getUpdatedAt()),
                item.getSummary(),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnSegmentView> toStatutoryReturnSegmentViews(List<StatutoryReturnSegment> items) {
        List<StatutoryReturnSegmentView> views = new ArrayList<>();
        for (StatutoryReturnSegment item : items) {
            views.add(toStatutoryReturnSegmentView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnSegmentView(StatutoryReturnSegmentView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedUpdatedAt + (double) parsedVersion;
    }
}

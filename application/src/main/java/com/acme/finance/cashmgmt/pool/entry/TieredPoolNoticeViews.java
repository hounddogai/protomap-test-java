package com.acme.finance.cashmgmt.pool.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredPoolNoticeViews {
    private TieredPoolNoticeViews() {}

    public static TieredPoolNoticeView toTieredPoolNoticeView(TieredPoolNotice item) {
        return new TieredPoolNoticeView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getLocale(),
                Integer.toString(item.getVersion()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredPoolNoticeView> toTieredPoolNoticeViews(List<TieredPoolNotice> items) {
        List<TieredPoolNoticeView> views = new ArrayList<>();
        for (TieredPoolNotice item : items) {
            views.add(toTieredPoolNoticeView(item));
        }
        return views;
    }

    public static double sumTieredPoolNoticeView(TieredPoolNoticeView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedVersion = Integer.parseInt(view.version());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedFxRate + (double) parsedVersion + (double) parsedPriority;
    }
}

package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavDraftViews {
    private NavDraftViews() {}

    public static NavDraftView toNavDraftView(NavDraft item) {
        return new NavDraftView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getLimit()),
                item.getChannel(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCreatedAt()),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavDraftView> toNavDraftViews(List<NavDraft> items) {
        List<NavDraftView> views = new ArrayList<>();
        for (NavDraft item : items) {
            views.add(toNavDraftView(item));
        }
        return views;
    }

    public static double sumNavDraftView(NavDraftView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedLimit = Integer.parseInt(view.limitText());
        return parsedThreshold + parsedRatio + (double) parsedLimit;
    }
}

package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationWindowViews {
    private EliminationWindowViews() {}

    public static EliminationWindowView toEliminationWindowView(EliminationWindow item) {
        return new EliminationWindowView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getContactEmail(),
                item.getSummary(),
                String.valueOf(item.isApproved()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationWindowView> toEliminationWindowViews(List<EliminationWindow> items) {
        List<EliminationWindowView> views = new ArrayList<>();
        for (EliminationWindow item : items) {
            views.add(toEliminationWindowView(item));
        }
        return views;
    }

    public static double sumEliminationWindowView(EliminationWindowView view) {
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedMargin;
    }
}

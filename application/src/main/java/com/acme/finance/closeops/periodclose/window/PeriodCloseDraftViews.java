package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseDraftViews {
    private PeriodCloseDraftViews() {}

    public static PeriodCloseDraftView toPeriodCloseDraftView(PeriodCloseDraft item) {
        return new PeriodCloseDraftView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getFiscalPeriod(),
                Integer.toString(item.getUpdatedAt()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseDraftView> toPeriodCloseDraftViews(List<PeriodCloseDraft> items) {
        List<PeriodCloseDraftView> views = new ArrayList<>();
        for (PeriodCloseDraft item : items) {
            views.add(toPeriodCloseDraftView(item));
        }
        return views;
    }

    public static double sumPeriodCloseDraftView(PeriodCloseDraftView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return parsedMinimum + (double) parsedUpdatedAt;
    }
}

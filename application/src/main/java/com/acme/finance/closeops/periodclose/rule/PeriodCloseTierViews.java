package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseTierViews {
    private PeriodCloseTierViews() {}

    public static PeriodCloseTierView toPeriodCloseTierView(PeriodCloseTier item) {
        return new PeriodCloseTierView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Text.truncate(item.getNotes(), 120),
                item.getGlAccount(),
                item.getUnit(),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseTierView> toPeriodCloseTierViews(List<PeriodCloseTier> items) {
        List<PeriodCloseTierView> views = new ArrayList<>();
        for (PeriodCloseTier item : items) {
            views.add(toPeriodCloseTierView(item));
        }
        return views;
    }

    public static double sumPeriodCloseTierView(PeriodCloseTierView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedEndsAt;
    }
}

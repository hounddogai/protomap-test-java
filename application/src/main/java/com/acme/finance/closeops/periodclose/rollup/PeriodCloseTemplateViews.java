package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseTemplateViews {
    private PeriodCloseTemplateViews() {}

    public static PeriodCloseTemplateView toPeriodCloseTemplateView(PeriodCloseTemplate item) {
        return new PeriodCloseTemplateView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseTemplateView> toPeriodCloseTemplateViews(List<PeriodCloseTemplate> items) {
        List<PeriodCloseTemplateView> views = new ArrayList<>();
        for (PeriodCloseTemplate item : items) {
            views.add(toPeriodCloseTemplateView(item));
        }
        return views;
    }

    public static double sumPeriodCloseTemplateView(PeriodCloseTemplateView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedCreatedAt + parsedDiscount;
    }
}

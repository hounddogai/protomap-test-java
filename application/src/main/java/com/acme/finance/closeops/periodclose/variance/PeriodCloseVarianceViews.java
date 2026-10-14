package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseVarianceViews {
    private PeriodCloseVarianceViews() {}

    public static PeriodCloseVarianceView toPeriodCloseVarianceView(PeriodCloseVariance item) {
        return new PeriodCloseVarianceView(
                item.getCode(),
                item.getTitle(),
                item.getSegment(),
                item.getDescription(),
                String.valueOf(item.isArchived()),
                item.getNotes(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getGlAccount(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseVarianceView> toPeriodCloseVarianceViews(List<PeriodCloseVariance> items) {
        List<PeriodCloseVarianceView> views = new ArrayList<>();
        for (PeriodCloseVariance item : items) {
            views.add(toPeriodCloseVarianceView(item));
        }
        return views;
    }

    public static double sumPeriodCloseVarianceView(PeriodCloseVarianceView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedWindowDays + (double) parsedCapacity + parsedWeight;
    }
}

package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodClosePreferenceViews {
    private PeriodClosePreferenceViews() {}

    public static PeriodClosePreferenceView toPeriodClosePreferenceView(PeriodClosePreference item) {
        return new PeriodClosePreferenceView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getUnit(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodClosePreferenceView> toPeriodClosePreferenceViews(List<PeriodClosePreference> items) {
        List<PeriodClosePreferenceView> views = new ArrayList<>();
        for (PeriodClosePreference item : items) {
            views.add(toPeriodClosePreferenceView(item));
        }
        return views;
    }

    public static double sumPeriodClosePreferenceView(PeriodClosePreferenceView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedStartsAt + (double) parsedValueDate + parsedFxRate;
    }
}

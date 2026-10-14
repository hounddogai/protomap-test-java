package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledEliminationNoticeViews {
    private ScheduledEliminationNoticeViews() {}

    public static ScheduledEliminationNoticeView toScheduledEliminationNoticeView(ScheduledEliminationNotice item) {
        return new ScheduledEliminationNoticeView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getCostCenter(),
                Text.truncate(item.getCountry(), 120),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getQuantity()),
                item.getTimezone(),
                Text.truncate(item.getReviewer(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledEliminationNoticeView> toScheduledEliminationNoticeViews(List<ScheduledEliminationNotice> items) {
        List<ScheduledEliminationNoticeView> views = new ArrayList<>();
        for (ScheduledEliminationNotice item : items) {
            views.add(toScheduledEliminationNoticeView(item));
        }
        return views;
    }

    public static double sumScheduledEliminationNoticeView(ScheduledEliminationNoticeView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedWeight + (double) parsedQuantity + parsedMaximum;
    }
}

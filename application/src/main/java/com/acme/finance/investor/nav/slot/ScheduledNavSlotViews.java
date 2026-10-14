package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledNavSlotViews {
    private ScheduledNavSlotViews() {}

    public static ScheduledNavSlotView toScheduledNavSlotView(ScheduledNavSlot item) {
        return new ScheduledNavSlotView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Text.truncate(item.getName(), 120),
                Text.truncate(item.getCurrency(), 64),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledNavSlotView> toScheduledNavSlotViews(List<ScheduledNavSlot> items) {
        List<ScheduledNavSlotView> views = new ArrayList<>();
        for (ScheduledNavSlot item : items) {
            views.add(toScheduledNavSlotView(item));
        }
        return views;
    }

    public static double sumScheduledNavSlotView(ScheduledNavSlotView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedAmount + parsedMinimum + (double) parsedLimit;
    }
}

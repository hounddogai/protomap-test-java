package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictPoolOverrideViews {
    private StrictPoolOverrideViews() {}

    public static StrictPoolOverrideView toStrictPoolOverrideView(StrictPoolOverride item) {
        return new StrictPoolOverrideView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getTimezone(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getEntityCode(),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictPoolOverrideView> toStrictPoolOverrideViews(List<StrictPoolOverride> items) {
        List<StrictPoolOverrideView> views = new ArrayList<>();
        for (StrictPoolOverride item : items) {
            views.add(toStrictPoolOverrideView(item));
        }
        return views;
    }

    public static double sumStrictPoolOverrideView(StrictPoolOverrideView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedUpdatedAt + parsedAmount + (double) parsedPriority;
    }
}

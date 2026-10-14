package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingFilingEntryViews {
    private RollingFilingEntryViews() {}

    public static RollingFilingEntryView toRollingFilingEntryView(RollingFilingEntry item) {
        return new RollingFilingEntryView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getName(),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingFilingEntryView> toRollingFilingEntryViews(List<RollingFilingEntry> items) {
        List<RollingFilingEntryView> views = new ArrayList<>();
        for (RollingFilingEntry item : items) {
            views.add(toRollingFilingEntryView(item));
        }
        return views;
    }

    public static double sumRollingFilingEntryView(RollingFilingEntryView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return (double) parsedLimit + parsedAmount + parsedExposure;
    }
}

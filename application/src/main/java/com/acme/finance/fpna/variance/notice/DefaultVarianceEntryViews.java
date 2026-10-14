package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultVarianceEntryViews {
    private DefaultVarianceEntryViews() {}

    public static DefaultVarianceEntryView toDefaultVarianceEntryView(DefaultVarianceEntry item) {
        return new DefaultVarianceEntryView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getPhone(), 40),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getLocale(), 40),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultVarianceEntryView> toDefaultVarianceEntryViews(List<DefaultVarianceEntry> items) {
        List<DefaultVarianceEntryView> views = new ArrayList<>();
        for (DefaultVarianceEntry item : items) {
            views.add(toDefaultVarianceEntryView(item));
        }
        return views;
    }

    public static double sumDefaultVarianceEntryView(DefaultVarianceEntryView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedFloorValue + (double) parsedRetries + (double) parsedTenorDays;
    }
}

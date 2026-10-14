package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultTaxReturnRequestViews {
    private DefaultTaxReturnRequestViews() {}

    public static DefaultTaxReturnRequestView toDefaultTaxReturnRequestView(DefaultTaxReturnRequest item) {
        return new DefaultTaxReturnRequestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getUnit(), 120),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultTaxReturnRequestView> toDefaultTaxReturnRequestViews(List<DefaultTaxReturnRequest> items) {
        List<DefaultTaxReturnRequestView> views = new ArrayList<>();
        for (DefaultTaxReturnRequest item : items) {
            views.add(toDefaultTaxReturnRequestView(item));
        }
        return views;
    }

    public static double sumDefaultTaxReturnRequestView(DefaultTaxReturnRequestView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedDurationMinutes + (double) parsedAttempts + parsedMaximum;
    }
}

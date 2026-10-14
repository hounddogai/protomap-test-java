package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnDigestViews {
    private TaxReturnDigestViews() {}

    public static TaxReturnDigestView toTaxReturnDigestView(TaxReturnDigest item) {
        return new TaxReturnDigestView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getSegment(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getCapacity()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnDigestView> toTaxReturnDigestViews(List<TaxReturnDigest> items) {
        List<TaxReturnDigestView> views = new ArrayList<>();
        for (TaxReturnDigest item : items) {
            views.add(toTaxReturnDigestView(item));
        }
        return views;
    }

    public static double sumTaxReturnDigestView(TaxReturnDigestView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedMargin = Double.parseDouble(view.marginText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedDurationMinutes + parsedMargin + (double) parsedValueDate;
    }
}

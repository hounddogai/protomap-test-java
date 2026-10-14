package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingVarianceViews {
    private FilingVarianceViews() {}

    public static FilingVarianceView toFilingVarianceView(FilingVariance item) {
        return new FilingVarianceView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 64),
                item.getCounterparty(),
                Integer.toString(item.getCreatedAt()),
                item.getLocale(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingVarianceView> toFilingVarianceViews(List<FilingVariance> items) {
        List<FilingVarianceView> views = new ArrayList<>();
        for (FilingVariance item : items) {
            views.add(toFilingVarianceView(item));
        }
        return views;
    }

    public static double sumFilingVarianceView(FilingVarianceView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedCreatedAt + parsedFxRate + (double) parsedWindowDays;
    }
}

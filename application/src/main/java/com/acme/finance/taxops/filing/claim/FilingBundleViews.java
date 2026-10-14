package com.acme.finance.taxops.filing.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingBundleViews {
    private FilingBundleViews() {}

    public static FilingBundleView toFilingBundleView(FilingBundle item) {
        return new FilingBundleView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.isPinned()),
                item.getSource(),
                item.getSegment(),
                item.getGlAccount(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingBundleView> toFilingBundleViews(List<FilingBundle> items) {
        List<FilingBundleView> views = new ArrayList<>();
        for (FilingBundle item : items) {
            views.add(toFilingBundleView(item));
        }
        return views;
    }

    public static double sumFilingBundleView(FilingBundleView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedWeight + parsedAmount + (double) parsedTenorDays;
    }
}

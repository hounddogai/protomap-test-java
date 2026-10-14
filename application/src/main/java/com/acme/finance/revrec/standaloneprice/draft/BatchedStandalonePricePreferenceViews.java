package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedStandalonePricePreferenceViews {
    private BatchedStandalonePricePreferenceViews() {}

    public static BatchedStandalonePricePreferenceView toBatchedStandalonePricePreferenceView(BatchedStandalonePricePreference item) {
        return new BatchedStandalonePricePreferenceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedStandalonePricePreferenceView> toBatchedStandalonePricePreferenceViews(List<BatchedStandalonePricePreference> items) {
        List<BatchedStandalonePricePreferenceView> views = new ArrayList<>();
        for (BatchedStandalonePricePreference item : items) {
            views.add(toBatchedStandalonePricePreferenceView(item));
        }
        return views;
    }

    public static double sumBatchedStandalonePricePreferenceView(BatchedStandalonePricePreferenceView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedMaximum + (double) parsedSequence + (double) parsedWindowDays;
    }
}

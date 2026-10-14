package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedFilingSummaryViews {
    private WeightedFilingSummaryViews() {}

    public static WeightedFilingSummaryView toWeightedFilingSummaryView(WeightedFilingSummary item) {
        return new WeightedFilingSummaryView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getExternalRef(), 40),
                item.getCountry(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedFilingSummaryView> toWeightedFilingSummaryViews(List<WeightedFilingSummary> items) {
        List<WeightedFilingSummaryView> views = new ArrayList<>();
        for (WeightedFilingSummary item : items) {
            views.add(toWeightedFilingSummaryView(item));
        }
        return views;
    }

    public static double sumWeightedFilingSummaryView(WeightedFilingSummaryView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}

package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceMetricViews {
    private StandalonePriceMetricViews() {}

    public static StandalonePriceMetricView toStandalonePriceMetricView(StandalonePriceMetric item) {
        return new StandalonePriceMetricView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getLocale(), 120),
                Text.truncate(item.getRegion(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceMetricView> toStandalonePriceMetricViews(List<StandalonePriceMetric> items) {
        List<StandalonePriceMetricView> views = new ArrayList<>();
        for (StandalonePriceMetric item : items) {
            views.add(toStandalonePriceMetricView(item));
        }
        return views;
    }

    public static double sumStandalonePriceMetricView(StandalonePriceMetricView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedLimit + parsedWeight + (double) parsedUpdatedAt;
    }
}

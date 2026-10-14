package com.acme.finance.cashmgmt.forecast.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastSegmentViews {
    private ForecastSegmentViews() {}

    public static ForecastSegmentView toForecastSegmentView(ForecastSegment item) {
        return new ForecastSegmentView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.isActive()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getCategory(),
                item.getGlAccount(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastSegmentView> toForecastSegmentViews(List<ForecastSegment> items) {
        List<ForecastSegmentView> views = new ArrayList<>();
        for (ForecastSegment item : items) {
            views.add(toForecastSegmentView(item));
        }
        return views;
    }

    public static double sumForecastSegmentView(ForecastSegmentView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return (double) parsedQuantity + parsedWeight + parsedInterestRate;
    }
}

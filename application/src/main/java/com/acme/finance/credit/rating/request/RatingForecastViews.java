package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingForecastViews {
    private RatingForecastViews() {}

    public static RatingForecastView toRatingForecastView(RatingForecast item) {
        return new RatingForecastView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getBatchSize()),
                item.getCounterparty(),
                item.getFiscalPeriod(),
                Integer.toString(item.getStartsAt()),
                item.getTimezone(),
                String.valueOf(item.isPinned()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingForecastView> toRatingForecastViews(List<RatingForecast> items) {
        List<RatingForecastView> views = new ArrayList<>();
        for (RatingForecast item : items) {
            views.add(toRatingForecastView(item));
        }
        return views;
    }

    public static double sumRatingForecastView(RatingForecastView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedBatchSize + (double) parsedStartsAt;
    }
}

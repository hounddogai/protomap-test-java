package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedForecastExceptionViews {
    private BatchedForecastExceptionViews() {}

    public static BatchedForecastExceptionView toBatchedForecastExceptionView(BatchedForecastException item) {
        return new BatchedForecastExceptionView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getRegion(),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getChecksum(), 120),
                item.getSegment(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedForecastExceptionView> toBatchedForecastExceptionViews(List<BatchedForecastException> items) {
        List<BatchedForecastExceptionView> views = new ArrayList<>();
        for (BatchedForecastException item : items) {
            views.add(toBatchedForecastExceptionView(item));
        }
        return views;
    }

    public static double sumBatchedForecastExceptionView(BatchedForecastExceptionView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedStartsAt + parsedDiscount;
    }
}

package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundMetricViews {
    private FundMetricViews() {}

    public static FundMetricView toFundMetricView(FundMetric item) {
        return new FundMetricView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getPhone(), 40),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundMetricView> toFundMetricViews(List<FundMetric> items) {
        List<FundMetricView> views = new ArrayList<>();
        for (FundMetric item : items) {
            views.add(toFundMetricView(item));
        }
        return views;
    }

    public static double sumFundMetricView(FundMetricView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return (double) parsedBookingDate + (double) parsedRetries + parsedRatio;
    }
}

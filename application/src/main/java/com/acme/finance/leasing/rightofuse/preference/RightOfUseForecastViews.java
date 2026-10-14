package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseForecastViews {
    private RightOfUseForecastViews() {}

    public static RightOfUseForecastView toRightOfUseForecastView(RightOfUseForecast item) {
        return new RightOfUseForecastView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getTimezone(), 40),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseForecastView> toRightOfUseForecastViews(List<RightOfUseForecast> items) {
        List<RightOfUseForecastView> views = new ArrayList<>();
        for (RightOfUseForecast item : items) {
            views.add(toRightOfUseForecastView(item));
        }
        return views;
    }

    public static double sumRightOfUseForecastView(RightOfUseForecastView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedLimit + parsedInterestRate + (double) parsedQuantity;
    }
}

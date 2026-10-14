package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateForecastViews {
    private TemplateForecastViews() {}

    public static TemplateForecastView toTemplateForecastView(TemplateForecast item) {
        return new TemplateForecastView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getOwnerId(), 64),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isApproved()),
                item.getSource(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateForecastView> toTemplateForecastViews(List<TemplateForecast> items) {
        List<TemplateForecastView> views = new ArrayList<>();
        for (TemplateForecast item : items) {
            views.add(toTemplateForecastView(item));
        }
        return views;
    }

    public static double sumTemplateForecastView(TemplateForecastView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return parsedMinimum + (double) parsedExpiresAt + parsedFloorValue;
    }
}

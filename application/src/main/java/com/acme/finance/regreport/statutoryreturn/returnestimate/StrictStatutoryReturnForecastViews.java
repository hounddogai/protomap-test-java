package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictStatutoryReturnForecastViews {
    private StrictStatutoryReturnForecastViews() {}

    public static StrictStatutoryReturnForecastView toStrictStatutoryReturnForecastView(StrictStatutoryReturnForecast item) {
        return new StrictStatutoryReturnForecastView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getCostCenter(), 40),
                item.getCountry(),
                item.getTimezone(),
                item.getInvoiceRef(),
                Text.truncate(item.getReviewer(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictStatutoryReturnForecastView> toStrictStatutoryReturnForecastViews(List<StrictStatutoryReturnForecast> items) {
        List<StrictStatutoryReturnForecastView> views = new ArrayList<>();
        for (StrictStatutoryReturnForecast item : items) {
            views.add(toStrictStatutoryReturnForecastView(item));
        }
        return views;
    }

    public static double sumStrictStatutoryReturnForecastView(StrictStatutoryReturnForecastView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedDiscount + parsedMargin;
    }
}

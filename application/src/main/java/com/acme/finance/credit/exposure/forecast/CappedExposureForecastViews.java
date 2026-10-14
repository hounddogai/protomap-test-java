package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedExposureForecastViews {
    private CappedExposureForecastViews() {}

    public static CappedExposureForecastView toCappedExposureForecastView(CappedExposureForecast item) {
        return new CappedExposureForecastView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getChecksum(), 40),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getSource(),
                Integer.toString(item.getAttempts()),
                item.getExternalRef(),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedExposureForecastView> toCappedExposureForecastViews(List<CappedExposureForecast> items) {
        List<CappedExposureForecastView> views = new ArrayList<>();
        for (CappedExposureForecast item : items) {
            views.add(toCappedExposureForecastView(item));
        }
        return views;
    }

    public static double sumCappedExposureForecastView(CappedExposureForecastView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedBookingDate + (double) parsedQuantity + parsedTaxRate;
    }
}

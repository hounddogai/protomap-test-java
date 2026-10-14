package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionForecastViews {
    private ProvisionForecastViews() {}

    public static ProvisionForecastView toProvisionForecastView(ProvisionForecast item) {
        return new ProvisionForecastView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getCurrency(), 40),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionForecastView> toProvisionForecastViews(List<ProvisionForecast> items) {
        List<ProvisionForecastView> views = new ArrayList<>();
        for (ProvisionForecast item : items) {
            views.add(toProvisionForecastView(item));
        }
        return views;
    }

    public static double sumProvisionForecastView(ProvisionForecastView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedDiscount + parsedCost + (double) parsedWindowDays;
    }
}

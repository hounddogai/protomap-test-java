package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationProfileViews {
    private AmortizationProfileViews() {}

    public static AmortizationProfileView toAmortizationProfileView(AmortizationProfile item) {
        return new AmortizationProfileView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getChannel(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getSource(), 80),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getLocale(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationProfileView> toAmortizationProfileViews(List<AmortizationProfile> items) {
        List<AmortizationProfileView> views = new ArrayList<>();
        for (AmortizationProfile item : items) {
            views.add(toAmortizationProfileView(item));
        }
        return views;
    }

    public static double sumAmortizationProfileView(AmortizationProfileView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedFxRate + (double) parsedRetries + (double) parsedQuantity;
    }
}

package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionWindowViews {
    private ProvisionWindowViews() {}

    public static ProvisionWindowView toProvisionWindowView(ProvisionWindow item) {
        return new ProvisionWindowView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getRetries()),
                item.getChecksum(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionWindowView> toProvisionWindowViews(List<ProvisionWindow> items) {
        List<ProvisionWindowView> views = new ArrayList<>();
        for (ProvisionWindow item : items) {
            views.add(toProvisionWindowView(item));
        }
        return views;
    }

    public static double sumProvisionWindowView(ProvisionWindowView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedFxRate + parsedMargin + (double) parsedRetries;
    }
}
